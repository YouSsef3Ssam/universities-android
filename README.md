# 🎓 University App - UAE

A modern Android application built with **Jetpack Compose**, following **Clean Architecture** and **MVI**, designed to list and show details of universities in the United Arab Emirates.

This project is built with **production-level standards**, high scalability, and strict architectural enforcement.

---

## 🎥 Demo Video

A demo video is provided to showcase the app functionality and user experience.

▶️ **Watch the demo video:**  
[Open Demo Video](demo/university-app-demo.mp4)

---

## 📱 Features

- **Dynamic University Listing**: Fetches universities in the UAE from a remote API.
- **Single Source of Truth (SSOT)**: Implements offline-first logic using **Room Database**.
- **MVI Architecture**: Ensures predictable state management and unidirectional data flow.
- **Multi-Module Structure**: Scalable modularization for faster builds and clear separation of concerns.
- **Internationalization**: Full support for **English** and **Arabic** languages.
- **Custom Design System**: Consistent UI using a custom theme and foundation components.
- **Reactive Data Flow**: Uses **Kotlin Flow** to propagate data from the database to the UI.
- **Unit Testing**: High coverage for business logic and data mapping.

---

## 🏗️ Architecture & Tech Stack

### Architecture
- **Clean Architecture**: Decoupled layers (Data, Domain, Presentation).
- **MVI (Model-View-Intent)**: State-driven UI.
- **Reactive Programming**: Extensive use of **Flow** and **Coroutines**.

### Tech Stack
- **UI**: Jetpack Compose, Material 3, custom design system.
- **DI**: Hilt (Dagger Hilt).
- **Networking**: Retrofit + OkHttp.
- **Local Storage**: Room Database.
- **Navigation**: Type-safe Compose Navigation.
- **Utils**: Timber (logging), Pluto (debugging).

---

## 📦 Project Structure

The project is highly modularized to ensure maintainability and testability:

- **`:app`**: Entry point, sets up global configurations.
- **`:core:network`**: Centralized networking logic with Retrofit and interceptors.
- **`:core:ui`**: Foundation UI components, theme, and color system.
- **`:core:localization`**: Shared string resources and language handling.
- **`:core:common`**: Global utilities, base classes, and event bus.
- **`:feature:universitiesList`**: The main screen displaying the list of universities.
- **`:feature:universityDetails`**: Detailed view for a specific university.

---

## 🔍 Debugging & Inspection

### Pluto Integration
The project integrates **Pluto** for real-time inspection in **debug builds**:
- **Network inspection**: Monitor API calls, headers, and payloads.
- **Database inspection**: View and edit Room database entries on the fly.
- **Logging**: Correlate application logs with UI events.

---

## 🧪 Testing

The project emphasizes quality through comprehensive unit testing.

### Testing Tools
- **JUnit 5**: For unit testing.
- **MockK**: For mocking dependencies.
- **Google Truth**: For readable assertions.
- **Turbine**: For testing asynchronous Kotlin Flows.

### Coverage
- **ViewModels**: State transitions and event handling.
- **Use Cases**: Business logic and data sorting.
- **Repositories**: Data source coordination (Local vs. Remote).
- **Mappers**: Data integrity across layers.

---

## 🧹 Code Quality & Static Analysis

Strict quality rules are enforced via:
- **ktlint**: Consistent Kotlin code formatting.
- **detekt**: Detection of code smells and complexity.
- **Konsist**: Architectural linting to enforce layer boundaries and naming conventions.

### Git Hooks
- **Pre-commit**: Runs `ktlint` and `detekt`.
- **Pre-push**: Runs `Konsist` tests and all **Unit Tests**.

---

## 🚀 Getting Started

1. Clone the repository.
2. Open the project in **Android Studio (Hedgehog or newer)**.
3. Sync Gradle and ensure all dependencies are downloaded.
4. Run the `:app` module.

---

## ✍️ Author
**Youssef Essam**
