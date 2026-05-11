# 📝 JetNote - Modern Note-Taking App

JetNote is a simple yet powerful note-taking application for Android. The app is built entirely using the latest modern technologies in the Android ecosystem, providing a smooth experience and a beautiful user interface.

## ✨ Key Features

- **Create and Edit Notes**: Easily create new notes or edit existing ones.
- **Customizable Colors**: Support for customizing background color, title color, and content color for each note, making it easy to categorize and personalize.
- **Pin Notes**: Pin important notes to the top of the list.
- **Quick Search**: Built-in smart search bar helps you find notes quickly.
- **Quick Actions (Swipe to Dismiss)**: Swipe to delete notes conveniently.
- **Undo**: Support for undoing right after deleting to prevent accidental data loss.
- **Beautiful UI**: Designed with Material Design 3 guidelines, featuring a Staggered Grid layout.

## 🛠️ Tech Stack & Architecture

The project is built with the latest technologies and libraries:

- **Language**: [Kotlin](https://kotlinlang.org/) (100%)
- **UI Toolkit**: [Jetpack Compose](https://developer.android.com/jetpack/compose) - Modern toolkit for building native Android UI.
- **Design System**: [Material 3](https://m3.material.io/) - Google's latest design system.
- **Architecture**: MVVM (Model-View-ViewModel) combined with StateFlow for state management.
- **Local Database**: [Room Database](https://developer.android.com/training/data-storage/room) - Safe and efficient data storage right on the device.
- **Dependency Injection**: [Dagger Hilt](https://dagger.dev/hilt/) - Easy management of modules and components.
- **Asynchronous Programming**: [Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) & [Flow](https://kotlin.org/docs/flow.html) - Smooth data stream processing without blocking the UI.
- **Navigation**: [Navigation Compose](https://developer.android.com/jetpack/compose/navigation) - Managing transitions between screens in the application.

## 📁 Directory Structure

The project is organized with a clear structure:
- `components/`: Contains reusable UI components.
- `data/`: Contains Room database definitions (Database, DAO).
- `di/`: Contains dependency injection modules (Hilt).
- `model/`: Contains data modeling classes (e.g., `Note`).
- `navigation/`: Contains application navigation configurations.
- `repository/`: The intermediary layer communicating between ViewModel and Data Source.
- `screen/`: Contains main screens (UI) and corresponding ViewModels (e.g., HomeScreen, AddEditNoteScreen).
- `util/`: Contains utility functions (Time formatting, Helper functions, etc.).

## 🚀 Installation Guide

To run this project on your machine:

1. **System Requirements**: Ensure you have installed [Android Studio](https://developer.android.com/studio) (latest version recommended).
2. **Clone the repository**:
   ```bash
   git clone https://github.com/VoTrungKien-23520809/JetNote.git
   ```
3. Open Android Studio and select **Open an existing Android Studio project**.
4. Point to the cloned `JetNote` directory.
5. Wait for Android Studio to sync the Gradle files.
6. Connect your Android device or run an Emulator.
7. Click the **Run** button (green arrow) on the toolbar to build and install the application.

## 🤝 Contributing

All contributions to improve the app are welcome! You can:
- Open [Issues](issues) to report bugs or suggest new features.
- Create [Pull Requests](pulls) to contribute code.

---
*Developed with ❤️ using Jetpack Compose.*
