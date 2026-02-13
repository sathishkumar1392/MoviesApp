Movies App
A simple movie application built with Jetpack Compose that displays the latest movies using infinite scrolling and
allows users to view detailed information for each movie.

# 📱Features

Show latest movies (Now Playing)
Infinite scrolling using Paging 3
Movie details screen
Error handling for no internet connection
Retry support
Basic ViewModel unit tests

# 🛠️Technologies Used
Kotlin
Jetpack Compose
MVVM  + clean Architecture principles
Coroutines and Flow for asynchronous programming
Retrofit for network requests
Coil for image loading
Navigation Component for screen navigation
Paging 3 for infinite scrolling
JUnit and Mockito for unit testing

# 🏗️Architecture
The app follows the MVVM (Model-View-ViewModel) + clean Architecture principles.
Layers

Features → Compose UI + ViewModels
Domain → Business models + repository interface + use cases
Data → Retrofit API, DTOs, repository implementation, PagingSource

Infinite Scrolling
Paging 3 is used to efficiently load paginated movie data from TMDB API.
PagingSource handles page loading
Pager provides Flow<PagingData>
collectAsLazyPagingItems() renders paged data in Compose

🎬 Movie Details

When a movie is selected:
The movie ID is passed via navigation
Details are fetched from TMDB
UI state is handled using StateFlow
Loading and error states are properly managed.

🌐 Error Handling

Displays loading indicator during fetch
Shows retry option when offline
Prevents blank white screen on network failure

🧪 Testing
Basic unit tests are implemented for:
MovieDetailsViewModel
MovieListViewModel
Coroutine test utilities and Paging test helpers were used to validate state and data flow.

🔑 API Key
The TMDB API key is stored using local.properties and accessed via BuildConfig to avoid exposing it in the repository.

🧑‍💻 Author
Sathish
Android Developer
