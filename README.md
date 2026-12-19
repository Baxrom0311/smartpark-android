# SmartPark — Android Client

Kotlin / Jetpack Compose client for SmartPark. Browse parking lots, reserve a slot,
and watch availability change live as the sensors report in.

[![Kotlin](https://img.shields.io/badge/Kotlin-Compose-7F52FF?logo=kotlin&logoColor=white)](app/)
[![Hilt](https://img.shields.io/badge/DI-Hilt-4285F4?logo=android&logoColor=white)](app/src/main/java/com/smartpark/di/)
[![Material 3](https://img.shields.io/badge/Material-3-757575?logo=materialdesign&logoColor=white)](app/src/main/java/com/smartpark/ui/theme/)
[![License](https://img.shields.io/badge/license-MIT-green.svg)](LICENSE)

## Two roles, one app

- **Client** — `LotsListScreen` → `LotDetailScreen` → reserve → `MyReservationsScreen`
- **Lot owner** — `OwnerLotsScreen` and `OwnerLotStatsScreen` for occupancy figures

Navigation is centralised in `SmartParkNavHost` with routes in `Routes.kt`.

## Live updates

`SseClient` subscribes to the backend's server-sent-event stream, so a slot freeing
up appears without the user pulling to refresh. `AuthInterceptor` attaches the JWT
from `TokenStore` to every call, and refreshes it when the API answers 401.

## Architecture

```
ui/*Screen.kt  ──>  *ViewModel  ──>  Repository  ──>  SmartParkApi (Retrofit)
                                         └────────>  SseClient (live slot events)
```

MVVM with Hilt injection (`di/NetworkModule.kt`); DTOs are kept separate from UI
state in `data/model/`.

## Build

```bash
./gradlew :app:assembleDebug
./build.sh                      # see BUILD.md
```

Point the client at a running [smartpark-backend](https://github.com/Baxrom0311/smartpark-backend).

## License

MIT — see [LICENSE](LICENSE).
