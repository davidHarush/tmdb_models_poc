# TMDB Models POC

A proof-of-concept Android application demonstrating how a **new UI module** can be integrated on top of a **frozen legacy network layer** — without touching a single line of the existing network/data code.

---

## 🎯 POC Goal

> *"How can new UI models integrate into a large, complex legacy codebase with strict constraints?"*

This project simulates a real-world scenario where:
- The **network layer is frozen** — no modifications allowed
- A **new UI module** must be introduced cleanly
- **No DI framework** is used
- **No circular dependencies** between modules

---

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────┐
│  :ui  (pure presentation — zero :app imports)       │
│                                                     │
│  MovieDataSource       ← interface (contract)       │
│  MovieViewModel        ← knows only MovieDataSource │
│  MovieViewModelFactory                              │
│  MovieApp(factory)     ← receives factory from :app │
│  Screens, UiModels, Theme                           │
└─────────────────────────────────────────────────────┘
                  ▲  depends on
┌─────────────────────────────────────────────────────┐
│  :app  (legacy data layer + glue)                   │
│                                                     │
│  network/*   model/*   repository/*  ← FROZEN ❄️   │
│  MovieUiMapper          ← bridges both worlds       │
│  MovieRepositoryDataSource                          │
│    implements MovieDataSource                       │
│    uses MovieRepository + MovieUiMapper             │
│  MainActivity           ← creates factory, injects  │
└─────────────────────────────────────────────────────┘
```

### Dependency Direction
```
:app  →  :ui       (one-way, no circular dependency)
:ui   →  nothing from :app
```

---

## 🔑 Key Design Decisions

### 1. `BaseRequest` / `BaseResponse` — Old-School Network Pattern
All API calls follow the classic pattern used 5–6 years ago:

```kotlin
// Every request extends BaseRequest — only describes WHAT to call
class PopularMoviesRequest(page: Int) : BaseRequest() {
    override val endpoint = "/movie/popular"
    override val queryParams = mapOf("page" to page.toString())
}

// Every response extends BaseResponse<T> — parses the raw JSON
class PopularMoviesResponse(rawJson: String) : BaseResponse<List<Movie>>(rawJson) {
    override fun parse(): List<Movie> = Gson().fromJson(rawJson, Envelope::class.java).results
}
```

### 2. `NetworkManager` — Central HTTP Executor
Requests are **sent to** the manager, not self-executed. Uses a classic callback pattern:

```kotlin
NetworkManager.execute(
    request  = PopularMoviesRequest(page),
    callback = object : NetworkCallback {
        override fun onSuccess(json: String)       = cont.resume(json)
        override fun onError(exception: Exception) = cont.resumeWithException(exception)
    }
)
```

### 3. `MovieDataSource` Interface — The Bridge
The `:ui` module defines a contract. It has **no idea** how data is fetched:

```kotlin
// Defined in :ui
interface MovieDataSource {
    suspend fun getPopularMovies(): List<MovieUiModel>
    suspend fun searchMovies(query: String): List<MovieUiModel>
    suspend fun getMovieDetails(movieId: Int): MovieDetailsUiModel
}
```

### 4. `MovieRepositoryDataSource` — The Adapter (lives in `:app`)
The only class that knows both sides — maps legacy models → UI models:

```kotlin
class MovieRepositoryDataSource : MovieDataSource {
    private val repository = MovieRepository()

    override suspend fun getPopularMovies() =
        MovieUiMapper.toUiModelList(repository.getPopularMovies())
}
```

### 5. `MainActivity` — The Injector
Creates the concrete implementation and injects it — **no DI framework**:

```kotlin
val factory = MovieViewModelFactory(MovieRepositoryDataSource())
setContent { MovieApp(factory = factory) }
```

---

## 📡 API Endpoints Used

| Screen | Endpoint | Description |
|--------|----------|-------------|
| Popular | `GET /3/movie/popular` | List of popular movies |
| Search | `GET /3/search/movie?query=` | Search movies by title |
| Details | `GET /3/movie/{id}` | Full movie details |

API: [The Movie Database (TMDB)](https://www.themoviedb.org/documentation/api)

---

## 📦 Module Structure

```
themoviedb_poc/
├── app/                          ← Legacy data layer (FROZEN ❄️)
│   └── src/main/java/com/d/h/themoviedb_poc/
│       ├── network/
│       │   ├── core/
│       │   │   ├── BaseRequest.kt
│       │   │   ├── BaseResponse.kt
│       │   │   ├── NetworkManager.kt
│       │   │   ├── NetworkCallback.kt
│       │   │   └── NetworkException.kt
│       │   └── requests/
│       │       ├── PopularMoviesRequest/Response.kt
│       │       ├── SearchMoviesRequest/Response.kt
│       │       └── MovieDetailsRequest/Response.kt
│       ├── model/
│       │   ├── Movie.kt
│       │   └── MovieDetails.kt
│       ├── repository/
│       │   └── MovieRepository.kt
│       ├── mapper/
│       │   └── MovieUiMapper.kt       ← Glue: maps legacy → UI models
│       ├── datasource/
│       │   └── MovieRepositoryDataSource.kt  ← Implements :ui interface
│       └── MainActivity.kt            ← Creates & injects factory
│
└── ui/                           ← New UI layer (zero :app imports)
    └── src/main/java/com/d/h/ui/
        ├── datasource/
        │   └── MovieDataSource.kt     ← Interface (contract)
        ├── model/
        │   ├── MovieUiModel.kt
        │   └── MovieDetailsUiModel.kt
        ├── viewmodel/
        │   ├── MovieViewModel.kt      ← Uses only MovieDataSource
        │   └── MovieViewModelFactory.kt
        ├── screens/
        │   ├── PopularMoviesScreen.kt
        │   ├── SearchMoviesScreen.kt
        │   └── MovieDetailsScreen.kt
        ├── theme/
        │   ├── Color.kt
        │   └── Theme.kt
        └── MovieApp.kt                ← Root composable
```

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Kotlin |
| UI | Jetpack Compose + Material3 |
| Network | `HttpURLConnection` (manual, no Retrofit) |
| JSON Parsing | Gson |
| Image Loading | Coil |
| Async | Coroutines + `suspendCoroutine` bridge |
| Architecture | ViewModel + StateFlow + Interface injection |
| DI | ❌ None — manual instantiation |

---

## ▶️ Running the Project

1. Clone the repository
2. Open in Android Studio
3. The API key is already configured (`TMDB_API_KEY_REMOVED`)
4. Run on a device or emulator (minSdk 28)

