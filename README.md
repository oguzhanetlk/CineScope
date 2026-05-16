# CineScope

CineScope is a modern Android application for discovering movies, TV shows, and people with data from the TMDB API. It is built with Kotlin, Jetpack Compose, Clean Architecture, and MVVM.

## Features

- Browse popular, top-rated, now-playing, and upcoming movies and TV shows
- Search movies, TV shows, and people
- Save favorite movies and TV shows locally with Room
- View movie details, trailers, cast, directors, and similar titles
- View TV show seasons, episodes, networks, status, trailers, and cast
- View person details, biography, birth information, and filmography
- Infinite scrolling with Paging 3
- Dark, cinema-inspired Material 3 interface

## Architecture

The project follows Clean Architecture with a clear separation between data, domain, and presentation layers.

```text
data/
  local/         Room database and DAO classes
  remote/        Retrofit API and DTO classes
  repository/    Repository implementations
domain/
  model/         Domain models
  repository/    Repository contracts
  usecase/       Application use cases
presentation/
  components/    Shared Compose components
  navigation/    Navigation graph and routes
  screens/       Screens and ViewModels
  theme/         Material 3 theme
di/              Hilt dependency injection modules
```

## Tech Stack

| Area | Technologies |
| --- | --- |
| Language | Kotlin |
| UI | Jetpack Compose, Material 3 |
| Architecture | Clean Architecture, MVVM |
| Dependency Injection | Hilt |
| Networking | Retrofit, OkHttp |
| Local Storage | Room |
| Pagination | Paging 3 |
| Images | Coil |
| Async | Coroutines, Flow |
| Navigation | Navigation Compose |

## Setup

1. Get an API key from [TMDB](https://www.themoviedb.org/settings/api).
2. Add it to `gradle.properties`:

   ```properties
   TMDB_API_KEY=your_api_key_here
   ```

3. Open the project in Android Studio.
4. Sync Gradle and run the app.

## Notes

- The API key is read from Gradle properties and is not committed to source control.
- `local.properties`, build outputs, APK/AAB files, and signing keys are ignored by `.gitignore`.

## License

This project is shared for portfolio and educational purposes.
