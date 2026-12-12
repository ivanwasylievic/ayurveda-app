# ayurveda-app
IKu Studio – Authentic Ayurveda Android application

## Android development

Minimal offline Kotlin/Jetpack Compose shell, with English and Czech resources.
No accounts, network access, health recommendations, ads, or billing in this shell.

Build prerequisites: JDK 17, Android SDK 35 and Build Tools 35.0.0. Gradle is pinned
by the checked-in wrapper. An initial build needs network access for dependencies;
the installed application does not.

```sh
./gradlew --no-daemon :app:lintDebug :app:testDebugUnitTest :app:assembleDebug
```

Debug APK: `app/build/outputs/apk/debug/app-debug.apk`. With a connected Android
device or emulator, run `./gradlew :app:connectedDebugAndroidTest`. For the full
offline smoke check, install the APK, enable airplane mode and disable Wi-Fi;
launch it in Czech and English and verify the corresponding message on both launches.
