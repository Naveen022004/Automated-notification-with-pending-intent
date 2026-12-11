# Automated Notification with PendingIntent

A small Android application built with Kotlin and Jetpack Compose. It posts a notification and uses an immutable `PendingIntent` to reopen the app when the notification is tapped.

## Features

- Request the Android 13+ notification runtime permission when needed.
- Create a notification channel on Android 8.0 (API 26) and newer.
- Post a notification from the main screen.
- Open `MainActivity` when the notification is tapped.
- Automatically dismiss the notification after it is tapped.

## Tech stack

- Kotlin
- Jetpack Compose and Material 3
- AndroidX Core `NotificationCompat`
- Android Gradle Plugin 8.9.2
- Kotlin 2.0.21
- Gradle 8.11.1
- JDK 17

## Project structure

```text
.
├── app/
│   ├── build.gradle.kts
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml
│       │   ├── java/com/example/eteq8/MainActivity.kt
│       │   └── res/values/
│       └── androidTest/java/com/example/eteq8/NotificationScreenTest.kt
├── gradle/libs.versions.toml
├── .github/workflows/android-ci.yml
├── build.gradle.kts
├── gradle.properties
└── settings.gradle.kts
```

## Requirements

- Android Studio with Android SDK Platform 35
- JDK 17
- Gradle 8.11.1

The repository uses Gradle in GitHub Actions directly to avoid depending on a missing checked-in wrapper JAR. To generate the standard wrapper locally after installing Gradle 8.11.1, run:

```bash
gradle wrapper --gradle-version 8.11.1 --distribution-type bin
```

Then open the project root in Android Studio or run:

```bash
./gradlew testDebugUnitTest
./gradlew lintDebug
./gradlew assembleDebug
./gradlew bundleRelease
```

On Windows, use `gradlew.bat` instead of `./gradlew`.

## How it works

1. The app creates a notification channel on Android 8.0+.
2. On Android 13+, the app asks for `POST_NOTIFICATIONS` permission before posting.
3. `sendNotification()` creates an explicit intent targeting `MainActivity`.
4. `PendingIntent.getActivity()` wraps that intent using `FLAG_UPDATE_CURRENT | FLAG_IMMUTABLE`.
5. The notification attaches that pending intent with `setContentIntent()`.
6. Tapping the notification launches or returns to the app, and `setAutoCancel(true)` dismisses the notification.

## Notes

- Notifications can also be disabled by the user in Android system settings.
- The sample uses the system information icon as its notification small icon. Replace it with a branded monochrome drawable before publishing a production app.
- The UI test verifies that the notification screen and action button render. Device/emulator testing is still required to verify notification delivery and tap behavior on each Android version.
