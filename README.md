# CartLab - Smart Shopping List App

A modern Android shopping list application built with **Kotlin** and **Jetpack Compose**, featuring Apple-inspired UI design.

## Features

- **Multiple Shopping Lists** - Create and manage separate lists (Weekly Groceries, Healthy Snacks, Pasta Night, etc.)
- **Progress Tracking** - Visual progress bars showing completion percentage per list
- **Smart Categories** - Organize items by category (Fruits, Vegetables, Dairy & Eggs, Meat & Seafood, Bakery, Pantry, etc.)
- **Quantity Management** - Increment/decrement quantities with +/- controls
- **Item Completion** - Check off items as you shop with satisfying checkboxes
- **Quick Add from Presets** - Browse 60+ preset items organized by category
- **Camera Capture** - Take photos of items using your phone's camera
- **Search** - Quickly find items in the preset catalog
- **Swipe to Delete** - Remove items with a swipe gesture
- **Persistent Storage** - All data saved locally with Room database

## Screenshots

The app is inspired by these designs:

| Home Screen | List Detail | Add Items |
|:-----------:|:-----------:|:---------:|
| List cards with progress | Items with quantities | Category browsing |

## Tech Stack

- **Language**: Kotlin
- **UI**: Jetpack Compose with Material 3
- **Architecture**: MVVM (ViewModel + StateFlow)
- **Database**: Room (SQLite)
- **Image Loading**: Coil
- **Camera**: CameraX + FileProvider
- **Navigation**: Jetpack Navigation Compose
- **Permissions**: Accompanist Permissions

## Project Structure

```
app/src/main/java/com/cartlab/app/
├── data/
│   ├── model/          # Data classes (ShoppingList, ShoppingItem, Category, PresetItem)
│   ├── database/       # Room database, DAOs
│   └── repository/     # Data access layer
├── ui/
│   ├── theme/          # Colors, Typography, Theme (iOS-style)
│   ├── navigation/     # Navigation graph
│   ├── screens/        # HomeScreen, ListDetailScreen
│   └── components/     # Reusable composables (ListCard, ItemRow, AddItemSheet, etc.)
├── viewmodel/          # HomeViewModel, ListDetailViewModel
├── CartLabApplication.kt
└── MainActivity.kt
```

## Requirements

- Android Studio Hedgehog (2023.1.1) or newer
- JDK 17
- Android SDK 34
- Min SDK 26 (Android 8.0)

## Getting Started

1. Clone the repository
2. Open in Android Studio
3. Sync Gradle
4. Run on device/emulator (API 26+)

## Design

The app uses an **Apple-inspired design language** with:
- iOS system colors (Blue #007AFF, Green #34C759, Red #FF3B30)
- SF-style typography with various weights
- Rounded cards with subtle shadows
- Smooth animations and transitions
- Clean, minimal layout with plenty of whitespace
- Bottom sheets for item selection
- Swipe gestures for deletion

## License

MIT License
