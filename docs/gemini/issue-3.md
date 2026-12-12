# Gemini draft — requires human review

# Specifikace první offline Android kostry (Issue #2)

Tento dokument definuje úzký technický rozsah pro první sestavitelnou Android kostru aplikace **AYURVEDA APP** (větev `gemini/issue-2`). Neobsahuje zdrojový kód ani příkazy ke spuštění.

## 1. Minimální struktura projektu a verze
Implementátor založí monorepozitář s jedním aplikačním modulem (`app`) splňujícím offline-first zásady projektu.

*   **Základní komponenty:** Gradle Wrapper, jeden modul `app`, adresářová struktura pro vícejazyčné textové zdroje (`res/values/strings.xml`, `res/values-cs/strings.xml`).
*   **Závislostní a vývojové verze:** 
    *   *Assumptions:* Použijeme stabilní verzi jazyka Kotlin, Jetpack Compose UI toolkitu, Android Gradle Pluginu (AGP) a odpovídající cílové SDK dle aktuálních oficiálních doporučení Android Developers.
    *   *Ověření implementátorem:* Vzhledem k nemožnosti ověřit externí zdroje musí technik před zápisem do souborů `libs.versions.toml` nebo `build.gradle.kts` ručně ověřit v aktuální oficiální dokumentaci Androidu, které konkrétní číselné kombinace Kotlinu, Compose Compileru a AGP jsou plně vzájemně kompatibilní s cílovou verzí JDK.
*   **Omezení sítě a oprávnění:** Žádné `INTERNET` ani jiné runtime oprávnění v `AndroidManifest.xml`. Žádná závislost na cloudu, Gemini API, Room DB, reklamách či platebním SDK (Google Play Billing).

## 2. Návrh obrazovky a lokalizace (UI & Resources)
*   **Rozsah:** Jediná statická obrazovka (Jetpack Compose `Scaffold` + `Surface`) sloužící jako úvodní navigační bod.
*   **Obsah:** Zobrazení názvu aplikace ("Ayurveda Reference" / "Ájursvédská referenční příručka") a statického textu vymezujícího ne-lékařský charakter aplikace.
*   **Lokalizace:** Veškeré textové řetězce musí být uloženy výhradně v Android `strings.xml` (výchozí angličtina a česká mutace v `values-cs/strings.xml`). Žádné hardcoded texty v UI kódu.

## 3. Akceptační kritéria a kontrolní seznam (Acceptance Checks)
Následující body představují očekávaný důkaz splnění úkolu. *Návrh (plán) se jasně liší od skutečného výsledku (který bude ověřen lidským testerem po implementaci).*

1.  **Sestavení z čistého checkoutu:**
    *   *Očekávaný důkaz:* Úspěšné spuštění příkazu `./gradlew clean build` bez chybových hlášení na lokálním stroji s odpovídající verzí JDK.
    *   *Návrh vs. Výsledek:* Návrh předpokládá čisté závislosti; skutečný výsledek závisí na lokálním prostředí a ověření kompatibility verzí.
2.  **Statická analýza (Lint) a jednotkové testy:**
    *   *Očekávaný důkaz:* Výstup `./gradlew lint` bez varování/chyb v kritických pravidlech a úspěšný průběh základního testu sanity UI.
3.  **Sestavení debug APK:**
    *   *Očekávaný důkaz:* Vznik souboru `app-debug.apk` v příslušném výstupním adresáři.
4.  **Skutečné spuštění v režimu letadlo (Offline-first overení):**
    *   *Očekávaný důkaz:* Aplikace nainstalovaná na fyzickém zařízení s vypnutou Wi-Fi a mobilními daty (režim letadlo), bez přihlášení k účtu. Obrazovka se vykreslí správně v češtině (při nastaveném českém jazyku systému) i v angličtině (jako fallback/výchozí). Žádné síťové požadavky nesmí být detekovány.

## 4. Rizika a předpoklady
*   **Riziko:** Použití nekompatibilních verzí Jetpack Compose a Kotlinu v počáteční fázi.
*   **Mitigace:** Povinná kontrola kompatibility v oficiální matici verzí před prvním commitem.
*   **Předpoklad:** Projekt neobsahuje žádné skryté telemetrické knihovny ani analytické SDK.

## 5. Hranice k další fázi
*   Teprve po úspěšném splnění a lidském ověření výše uvedených bodů pro tuto kostru bude následovat další scoped úkol: **přidání jednoho názorného offline hesla** s dohledatelným historickým zdrojem, striktním oddělením tradice od moderní evidence a absencí jakýchkoliv diagnóz, léčby či dávkování.
*   Žádné úpravy větve `main`, žádné publikování ani spouštění placených služeb.
