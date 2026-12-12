# AYURVEDA APP — IKu Studio
## Project brief (initial)
Android-first, offline-first, no registration; Czech and English localization. Build a traditional Ayurveda educational reference, not a medical diagnostic or treatment service. Proposed stack: Kotlin, Jetpack Compose, Room, with automated tests and GitHub Actions. Keep data separate from presentation.
## Planned modules
Prakriti, Vikriti, Agni, Dravyaguna, Ahara, Dinacharya, Ritucharya, food analysis, herb reference and local diary. Preserve Sanskrit terminology with accessible translations. Distinguish classical teachings, later interpretations, contemporary practice and modern scientific evidence. Cite original sources when available; flag unverified claims. Do not invent references or present traditional assessments as medical diagnoses. No personalized medical treatment, unsafe herbal dosing, or unsupported health claims.
## Product model
Free edition with unobtrusive ads and selected feature limitations; Premium is an affordable annual subscription, not a one-time purchase or a monthly plan, and includes all Premium features without ads. Pricing and rollout require owner approval. Safety information, contraindications and health warnings remain free and accessible offline. Core architecture and offline functionality must not depend on a cloud AI service. Do not implement billing or enable paid services in early development.
## Development rules
Work on scoped tasks only. Never expose secrets, alter billing, merge to main, publish releases, or request access to unrelated repositories. Do not execute arbitrary model-generated commands. Propose small testable changes; distinguish completed work from suggestions. Record assumptions, tests and unresolved questions. Use a separate branch per issue and require human review before integration.
## Initial priorities
1. Define minimal viable scope and data model.
2. Establish Kotlin/Compose project and reproducible build.
3. Build offline reference and navigation with sample clearly marked data.
4. Add verified content and tests incrementally.
The first integration test is documentation only, not a runnable Android build.
