# Aurora Music architecture

## Architectural rules
1. UI depends on presentation state; presentation depends on domain use cases.
2. Domain has no Android, Compose, HTTP, database, or YouTube SDK dependency.
3. Data implements repository contracts declared by domain.
4. Platform-specific playback/player surfaces are behind interfaces and `expect/actual` only where required.
5. YouTube catalog metadata and playback are separate concerns.

## Core modules (logical modules initially kept in one KMP module)
- `core/model`: Song, Artist, Album, Playlist and identifiers.
- `core/player`: PlaybackController contract and playback state.
- `core/network`: YouTube metadata client using the official Data API.
- `core/database`: local library, history, playlists and cached metadata.
- `core/design`: palette, blur surfaces, typography, reusable components.
- `feature/*`: home, search, player, lyrics, library and settings.

Split into Gradle modules only when build time or team ownership justifies it.

## YouTube integration
- Search/catalog: YouTube Data API v3, subject to API key security, quota and policy.
- Playback: official YouTube embedded/player experience where supported.
- Do not treat a catalog video ID as a direct audio URL.
- Do not extract stream URLs or bypass ads, authentication, signature checks, DRM, or background-play restrictions.
- `PlaybackController` remains provider-agnostic so local files or another licensed provider can be added later.

## Persistence
- Room KMP for saved library data where supported by the selected versions.
- DataStore or a small settings repository for theme preferences.
- Never persist API secrets in source control or the app binary; use a backend proxy for sensitive credentials where appropriate.

## UI navigation
Home / Search / Explore / Library / Settings; global mini-player; full player; queue; lyrics.

## Roadmap
1. Bootstrap project and design system.
2. Add navigation, responsive shell and sample catalog data.
3. Add YouTube metadata search adapter.
4. Add platform player adapter using supported player integration.
5. Add local database, playlists, history and settings persistence.
6. Add lyrics provider abstraction and synchronized-lyrics UI.
7. Add Android media-session/notification integration only for playback sources and modes permitted by their provider.
8. Package installers and CI builds for each desktop OS and Android.
