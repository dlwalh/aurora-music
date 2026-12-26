# Aurora Music

A clean-room Kotlin Multiplatform music client foundation with a dark Linux-inspired glass UI.

## Targets
- Android
- Desktop: Windows, Linux, macOS (Compose Desktop)

## Important YouTube integration boundary
YouTube Data API can be used for catalog metadata and search. Playback must use a YouTube-supported player/embed flow and comply with YouTube's terms and player requirements. There is no public YouTube Music API that grants third-party apps arbitrary audio-stream access or unrestricted background playback. This project deliberately does not extract media URLs, bypass player restrictions, or implement signature/DRM workarounds.

## Project layout
- `composeApp/src/commonMain`: shared UI, domain models, provider contracts and theme
- `composeApp/src/androidMain`: Android entry point and platform integrations
- `composeApp/src/desktopMain`: desktop entry point
- `docs/ARCHITECTURE.md`: architecture and implementation roadmap

## Open in Android Studio / IntelliJ
Create/import a Kotlin Multiplatform project with Android and Desktop targets using the official JetBrains wizard, then copy the `composeApp/src` tree into the generated module. This keeps Gradle plugin and SDK versions aligned with the installed IDE/toolchain.

Official setup: https://kotlinlang.org/docs/multiplatform/quickstart.html
