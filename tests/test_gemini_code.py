from unittest import TestCase, main
from unittest.mock import patch
import base64
import json
import os

from scripts import gemini_code as gate

BASE = "a" * 40
CODE = "app/src/main/java/cz/iku/ayurveda/MainActivity.kt"
XML = "app/src/main/res/values-cs/strings.xml"
TARGET = "gemini/code-4"
SAMPLE = {"files": [{"path": CODE, "content": "package cz.iku.ayurveda\n"}]}


def issue(path=CODE, owner="owner", public=True):
    return {"action": "opened", "repository": {"full_name": gate.REPO, "private": not public,
            "owner": {"login": "owner"}}, "issue": {"number": 4, "user": {"login": owner},
            "title": "[gemini] Test", "body": "gemini-base: " + BASE + "\ngemini-file: " + path}}


class GateTest(TestCase):
    def test_owner_base_paths(self):
        self.assertEqual(gate.metadata(issue(), BASE)[:3], (4, BASE, [CODE]))

    def test_nonowners_and_private(self):
        for event in (issue(owner="another"), issue(public=False)):
            with self.assertRaises(gate.GateError):
                gate.metadata(event, BASE)

    def test_wrong_base_or_unsafe_paths(self):
        for path, ref in ((CODE, "b" * 40), ("gradlew", BASE), ("app/build.gradle.kts", BASE),
                          ("app/src/main/AndroidManifest.xml", BASE), (".github/a.yml", BASE),
                          ("app/src/main/java/cz/../Main.kt", BASE)):
            with self.subTest(path=path), self.assertRaises(gate.GateError):
                gate.metadata(issue(path), ref)

    def test_regular_text_or_android_resource_only(self):
        self.assertEqual(gate.validate(SAMPLE, [CODE]), SAMPLE["files"])
        data = {"files": [{"path": XML, "content": '<resources><string name="ok">ano</string></resources>'}]}
        self.assertEqual(gate.validate(data, [XML]), data["files"])

    def test_duplicate_unknown_oversized_stats(self):
        for data in ({"files": SAMPLE["files"] * 2}, {"files": SAMPLE["files"], "command": "ignored"},
                     {"files": [{"path": CODE, "content": "a" * 20_001}]},
                     {"files": [{"path": CODE, "content": "\x00"}]}):
            with self.subTest(), self.assertRaises(gate.GateError):
                gate.validate(data, [CODE, XML])
        with self.assertRaises(gate.GateError):
            gate.strict_json('{"files":[],"files":[]}')

    def test_protect_xml_and_outside_task_path(self):
        for definition in ("<!DOCTYPE resources><resources/>", "<foo/>", "<resources>"):
            with self.assertRaises(gate.GateError):
                gate.validate({"files": [{"path": XML, "content": definition}]}, [XML])
        with self.assertRaises(gate.GateError):
            gate.validate(SAMPLE, [XML])

    def test_preflight_halts_before_model(self):
        with patch.dict(os.environ, {}, clear=True), patch.object(gate, "remote") as call:
            with self.assertRaisesRegex(gate.GateError, "Free tier not confirmed"):
                gate.main()
        call.assert_not_called()
        with patch.object(gate, "github", return_value={"ref": TARGET}), patch.object(gate, "remote") as call:
            with self.assertRaisesRegex(gate.GateError, "Branch already exists"):
                gate.generate(4, BASE, [CODE], "test", "")
        call.assert_not_called()

    def test_existing_object_modes_and_case(self):
        for modes in ({CODE: "120000"}, {"app/src/main/java/cz": "160000"},
                      {"app/src/main/java/CZ": "040000"}):
            with self.assertRaises(gate.GateError):
                gate.verify_file_types(modes, [CODE])

    def test_stage_uses_atomic_new_ref_only(self):
        encoded = base64.b64encode(json.dumps(SAMPLE).encode()).decode()
        with patch.object(gate, "base_tree", return_value=("b" * 40, {})), patch.object(
            gate, "github", side_effect=[None, {"sha": "c" * 40}, {"sha": "d" * 40},
                                        {"ref": "refs/heads/" + TARGET, "object": {"sha": "d" * 40}}]
        ) as api:
            gate.publish(4, BASE, [CODE], encoded)
        self.assertEqual(api.call_args_list[1].args[1]["base_tree"], "b" * 40)
        self.assertEqual(api.call_args_list[2].args[1]["parents"], [BASE])
        self.assertEqual(api.call_args_list[3].args[1]["ref"], "refs/heads/" + TARGET)


if __name__ == "__main__":
    main()
