<div align="center">
  <img src="docs/assets/vaelor-logo.png" alt="Vaelor Logo" width="120" />
  <h1>Vaelor</h1>
  <p>A native Android authentication app built with <strong>Kotlin</strong>, <strong>Jetpack Compose</strong>, <strong>Material 3</strong>, and <strong>MVVM</strong>.</p>
</div>

## Product Preview (User Journey)

<p align="center">
  <img src="docs/assets/vaelor-user-journey.png" alt="Vaelor Secure Authentication Flow: Create Account, Login, and Authenticated Home Dashboard" width="100%" />
</p>

## App Screenshots

<table align="center">
  <tr>
    <td align="center"><strong>Splash Screen</strong></td>
    <td align="center"><strong>Login Screen</strong></td>
    <td align="center"><strong>Home Screen</strong></td>
  </tr>
  <tr>
    <td><img src="docs/screenshots/splash-screen.jpg" width="240" alt="Vaelor Dark Splash Screen" /></td>
    <td><img src="docs/screenshots/login-screen.jpg" width="240" alt="Vaelor Login Screen" /></td>
    <td><img src="docs/screenshots/home-screen.jpg" width="240" alt="Vaelor Home Screen" /></td>
  </tr>
</table>


## Features
- **Login & Sign-Up Flow** — Email/password validation, password visibility toggle, loading states, and inline error feedback.
- **Unidirectional Data Flow (UDF)** — Strict separation between Compose UI, `ViewModel` state (`StateFlow`), and the data layer.
- **Session Handling** *(planned)* — JWT token storage with Jetpack DataStore for persistent sign-in across app restarts.
- **Protected Home Screen** — Authenticated view with clean sign-out state reset.

## Architecture

Vaelor follows the **MVVM** pattern using the **Backing Property** convention (`_uiState` private mutable / `uiState` public read-only):

```text
[View: LoginScreen]  <--reads State--  [ViewModel: LoginViewModel]  <--calls--  [Model: AuthRepository / Ktor]
        |                                          ^                                       |
   user taps/types                         updates LoginUiState                      returns JWT / Error
```

### Project Structure
```text
com.mdsahil.vaelor
├── ui/         # Jetpack Compose screens & Material 3 components
├── viewmodel/  # State classes (UiState) & ViewModels
├── data/       # Repositories, API models & local persistence
└── core/       # Shared utilities, validation helpers & constants
```

## Tech Stack
- **Language:** Kotlin
- **UI:** Jetpack Compose, Material 3
- **State & Lifecycle:** `ViewModel`, `StateFlow`, `lifecycle-viewmodel-compose`, Coroutines
- **Upcoming:** Ktor Client/Server (JWT Auth), Jetpack DataStore

## Getting Started
1. Clone the repository:
   ```bash
   git clone https://github.com/Mdsahil01/Vaelor.git
   ```
2. Open the project in **Android Studio**.
3. Let Gradle sync, then run the `app` configuration on an Android device (USB debugging) or emulator.

## Development Roadmap
Progress is tracked via GitHub Issues:
- [x] **#1** Project Foundation & MVVM Package Structure
- [x] **#2** Define `LoginUiState`
- [x] **#3** Login Brain (`LoginViewModel`)
- [x] **#4** Compose UI (`LoginScreen`, `HomeScreen`, `MainActivity`)
- [ ] **#5** Data Layer Abstraction (`AuthRepository`)
- [ ] **#6** Real Backend (Ktor) & Session Persistence (DataStore)

---

## Author

**Mohammed Sahil**  
Android Developer · Building with Kotlin, Jetpack Compose & MVVM
- GitHub: [@Mdsahil01](https://github.com/Mdsahil01)
- LinkedIn: [linkedin.com/in/mdsahil01](https://linkedin.com/in/mdsahil01)

*If you found this architecture walkthrough useful, feel free to star the repository.*