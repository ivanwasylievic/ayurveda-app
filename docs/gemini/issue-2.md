# Gemini draft — requires human review

# Architektura MVP a specifikace pilotního projektu: Ayurveda App (IKu Studio)

Tento dokument představuje úvodní návrh minimálního životaschopného produktu (MVP) pro Android aplikaci zaměřenou na tradiční ájurvédské vzdělávání. Projekt funguje striktně offline, bez registrace a bez závislosti na cloudu či AI službách.

## 1. Rozsah MVP a datový model
* **Cílová platforma:** Android (Kotlin, Jetpack Compose, lokální databáze Room).
* **Lokalizace:** České a anglické uživatelské rozhraní i obsahová data.
* **Obsahové moduly v MVP:** 
  1. *Prakriti & Vikriti* (základní dotazníky pro orientační seznámení s dóšami).
  2. *Dravyaguna & Herbář* (vyhledávání bylin a potravin).
  3. *Dinacharya* (denní režim).
* **Oddělení dat a prezentace:** Veškerá textová a referenční data jsou uložena odděleně od UI logiky (v JSON/Room assetech).
* **Bezpečnost a etika:** Aplikace explicitně slouží pouze k **vzdělávacím účelům**. Jasně odděluje klasické učení, moderní vědecké poznatky a neověřená tvrzení. Nikdy neposkytuje lékařské diagnózy, individuální léčbu ani nebezpečná doporučení dávkování.

## 2. Architektonická rozhodnutí a předpoklady
* **Offline-first:** Veškerý obsah je součástí instalačního balíčku nebo stažen lokálně; aplikace nevyžaduje aktivní připojení k internetu.
* **Monetizace (příprava):** Architektura počítá s budoucím oddělením bezplatné verze (s reklamami a omezenými funkcemi) a placené verze (jednorázový nákup, bez reklam). V počáteční fázi **nejsou** implementovány žádné platby ani fakturační knihovny.
* **Zdroje:** Citace vycházejí pouze z reálných klasických textů nebo ověřených vědeckých studií. Žádné zdroje se nevymýšlejí.

## 3. Předpoklady, akceptační kontrola a rizika
* **Předpoklady:** Vývoj probíhá v izolovaných větvích (jeden úkol = jedna vetev), vyžaduje se lidská revize před každým sloučením. Nejsou spouštěny žádné externí příkazy ani prováděny změny v platebním systému.
* **Akceptační kontrola (Acceptance checks):**
  * Dokumentace je kompletně v češtině a nepřesahuje limit 650 slov.
  * Architektura striktně dodržuje oddělení tradičních nauk od vědeckých faktů.
  * Není vyžadována registrace uživatele ani cloudové API.
* **Rizika:** 
  * Riziko nesprávné interpretace ájurvédských konceptů jako medicínské diagnózy (ošetřeno varovnými texty v UI).
  * Chybějící ověřené překlady sanskrtských termínů (vyřešeno použitím standardizovaného glosáře).

---

## 4. Pět navazujících malých úloh (Task Breakdown)

### Úloha 1: Definice schématu Room databáze pro offline obsah
* **Celkový cíl:** Navrhnout strukturu tabulek pro byliny, články a dóšické dotazníky v Room.
* **Akceptační kritéria:**
  * Schéma podporuje bilingvní mutace (CZ/EN) pro všechny textové položky.
  * Tabulky oddělují klasický zdroj, moderní výzkum a poznámku o ověření.
  * Žádné závislosti na síťových modelech.

### Úloha 2: Základní navigační struktura v Jetpack Compose
* **Celkový cíl:** Vytvořit prázdnou kostru navigace mezi moduly Prakriti, Herbář a Dinacharya.
* **Akceptační kritéria:**
  * Implementován `NavHost` a spodní lišta (BottomBar) v Jetpack Compose.
  * Podpora přepínání jazyka (CZ/EN) v rozhraní.
  * Splněna podmínka offline dostupnosti bez externích knihoven.

### Úloha 3: Implementace modulu Prakriti (orientační dotazník)
* **Celkový cíl:** Sestavit obrazovku statického dotazníku pro určení konstituce podle vzorových dat.
* **Akceptační kritéria:**
  * Otázky a odpovědi jsou načítány z lokálního úložiště.
  * Výsledek slouží pouze k edukativním účelům s povinným varováním (disclaimer).
  * Nulové odesílání dat na server.

### Úloha 4: Příprava struktury pro bezplatnou a prémiovou verzi (Feature Flags)
* **Celkový cíl:** Vytvořit lokální správce funkcí (Feature Flag Manager) pro budoucí rozlišení Free a Paid edice.
* **Akceptační kritéria:**
  * Kód neobsahuje reálnou integraci plateb (Google Play Billing), pouze lokální přepínač pro testování.
  * Vybrané moduly lze softwarově uzamknout.
  * Žádné volání placených služeb.

### Úloha 5: Revize a doplnění edukačních disclaimerů a zdrojů
* **Celkový cíl:** Zkontrolovat veškeré textové šablony v aplikaci na přítomnost povinných právních a zdravotních upozornění.
* **Akceptační kritéria:**
  * Každá obrazovka s ájurvédskou radou obsahuje odkaz na informaci o nevědecké povaze nebo nutnosti konzultace s lékařem.
  * Seznam zdrojů obsahuje pouze reálné, ověřitelné odkazy bez fiktivních citací.
