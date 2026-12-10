# Předání projektu AYURVEDA APP — Dot / IKu Studio
Aktualizováno 10. 12. 2026. Tento soubor nahrazuje závislost na původním nastavovacím chatu. Další stav a rozhodnutí zapisuj sem nebo do navazující dokumentace a GitHub Issues.

## Role
Ivan je vlastník a schvaluje rozsah, náklady a integraci změn. Dot má koordinovat úkoly, kontrolovat výsledky Gemini a reportovat skutečný stav. GitHub je zdroj pravdy. Gemini je v této chvíli ověřený generátor dokumentačních návrhů, nikoli plnohodnotný programovací agent. Pro práci s kódem lze použít Codex nebo jiný schválený nástroj po ověření jeho schopností. Dot nemá předpokládat, že disponuje stejnými oprávněními jako původní chat; nejprve ověř přístup.

## Repozitář a instrukce
- https://github.com/ivanwasylievic/ayurveda-app (soukromý, hlavní větev main).
- Koncepce a pravidla: GEMINI.md na main.
- Záměr: Android Kotlin/Compose/Room, offline, bez registrace, CZ/EN, autentická tradiční ájurvéda s jasným oddělením vědecké evidence, bezpečností a ověřitelnými zdroji. Free s reklamou a omezením vybraných funkcí, jednorázově placená kompletní verze bez reklam; ceny a fakturace až po schválení.
- Plánované moduly: Prakriti, Vikriti, Agni, Dravyaguna, Ahara, Dinacharya, Ritucharya, analyzátor jídel, herbář a deník. Nezužuj dlouhodobý rozsah jen na pilotní MVP.

## Ověřená integrace
- GitHub Actions používá repository secret GEMINI_API_KEY; klíč nikdy nečti, nevypisuj ani neposílej v chatu. Účtování nezapínej. API kvóty jsou oddělené od předplatného Google AI Plus.
- Test připojení .github/workflows/gemini-test.yml: run 48504475344 dokončen úspěšně (model gemini-3.5-flash-lite).
- Pilot .github/workflows/gemini-issue-pilot.yml: nový Issue vytvořený vlastníkem s titulkem začínajícím přesně [gemini] spouští jeden omezený API požadavek; návrh Markdown uloží do gemini/issue-N, cesta docs/gemini/issue-N.md. Workflow neslučuje větve ani nespouští modelový kód. Limit odpovědi aktuálně 4096 tokenů, požadavek nejvýše 650 slov.
- Issue #1 selhal (neúplná odpověď, přesná původní příčina nezjištěna). Po úpravě konfigurace Issue #2 uspěl: https://github.com/ivanwasylievic/ayurveda-app/actions/runs/48505341580. Výstup byl skutečně přečten: https://github.com/ivanwasylievic/ayurveda-app/blob/gemini/issue-2/docs/gemini/issue-2.md. Zatím není začleněn do main.
- Zatím žádná ověřená kompilace, APK ani autonomní změny kódu.

## Nejbližší úkoly
1. Přečti GEMINI.md a návrh #2. Zkontroluj jej vůči celkové koncepci, odliš plán od hotové implementace. Zahrň nutnost vytvořit reprodukovatelný Android/Gradle základ před implementací navigace a Room. Upřesni klasifikaci zdrojů a pravidla zdravotní bezpečnosti.
2. Připrav malý backlog s akceptačními kritérii. Přednost: kostra Android projektu, CI/build, základní offline datové schéma, navigace, lokalizace, ukázková jasně označená data. Gemini může zatím vytvářet návrhy dokumentace v jednotlivých issues; jeho současné workflow nepřijímá kód k vykonání.
3. Po schválení Ivanem otestuj omezenou bezpečnou cestu pro návrhy zdrojového kódu a CI. Žádné automatické provádění libovolných příkazů z modelu, žádné automatické merge do main, žádná aktivace placených služeb, žádné zveřejnění aplikace. Každý úkol samostatná větev a kontrola člověkem.
4. U každého reportu uváděj poslední úspěšné a neúspěšné workflow, odkazy, skutečně vytvořené soubory, provedené testy, překážky a konkrétní další krok. Neuváděj vymyšlená procenta dokončení ani garantované termíny. Pokud narazíš na kvótu, zastav další volání a informuj Ivana, nepřepínej na placený režim.
5. Úlohy spouštěj jen v rámci skutečně dostupné kapacity a oprávnění. Nevytvářej neomezené smyčky ani automatické řetězce požadavků. Pravidelnost reportů a rozsah samostatné práce dohodni s Ivanem.

## Zdravotní a obsahová pravidla
Tradiční nauka není lékařská diagnóza; žádná individuální léčba ani nebezpečné dávkování. Odborná tvrzení a citace musí být ověřitelné. Neověřený obsah označ, nepublikuj ho jako potvrzený. Soukromá data uživatelů mají zůstat lokální.

