# 📝 Android Native Markdown & KaTeX Reader

A modern, high-performance **Native Android Markdown & KaTeX LaTeX Reader** built with **Kotlin**, **Jetpack Compose**, **Storage Access Framework (SAF)**, and **Markwon** targeting **Android 8.0 (API Level 26)** and above.

---

## ✨ Features

- **🚀 Native Rendering (Zero WebViews):** Powered by Markwon (`io.noties.markwon`) and `JLatexMath` for fast rendering, instant scrolling, and extremely low memory footprint.
- **📐 Inline & Block KaTeX LaTeX:** Full support for mathematical formulas (e.g., `$$ E = mc^2 $$` or `\( \frac{a}{b} \)`).
- **📂 Storage Access Framework (SAF):** Recursively open entire folder trees like VS Code or single Markdown documents securely via Android `DocumentFile`.
- **📱 Immersive Fullscreen Mode:** Automatic status and navigation bar hiding with transient swipe-to-show gestures (`WindowInsetsControllerCompat`).
- **🗂️ Collapsible File Explorer:** Left-side panel drawer with nested folder tree navigation, search/expand states, and visual file type indicators.
- **⚙️ Viewer Customization Panel:** Right-side panel drawer with:
  - Dark Mode / Light Mode toggle (Dark Slate vs. Snow White).
  - Font scaling slider (12sp to 32sp).
  - Immersive mode toggle.
- **🔄 Responsive Orientation:** Smooth layout adaptation across Portrait and Landscape orientations.

---

## 🛠️ Architecture & Tech Stack

- **Language:** Kotlin
- **UI Framework:** Jetpack Compose (Material3)
- **Minimum SDK:** API Level 26 (Android 8.0 Oreo)
- **Target SDK:** API Level 34
- **Markdown & Math Engine:** 
  - `io.noties.markwon:core:4.6.2`
  - `io.noties.markwon:ext-latex:4.6.2`
  - `io.noties.markwon:inline-parser:4.6.2`
- **File System Access:** `androidx.documentfile:documentfile:1.0.1` (SAF)

---

## 📁 Project Structure

```
Markdown Reader/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/markdownreader/
│   │   │   ├── model/
│   │   │   │   └── FileNode.kt             # Data model for folder tree nodes
│   │   │   ├── service/
│   │   │   │   └── DocumentTreeParser.kt    # Async SAF tree crawler & content reader
│   │   │   ├── ui/
│   │   │   │   ├── components/
│   │   │   │   │   ├── HomeScreenWelcome.kt  # Empty state welcome screen
│   │   │   │   │   ├── LeftDrawerExplorer.kt # Folder tree explorer drawer
│   │   │   │   │   ├── RightDrawerSettings.kt# Settings side panel
│   │   │   │   │   └── MarkdownViewer.kt    # Native Markwon + JLatexMath view container
│   │   │   │   ├── theme/
│   │   │   │   │   ├── Color.kt             # Dark/Light color schemes
│   │   │   │   │   └── Theme.kt             # Material3 theme setup
│   │   │   │   └── MainScreen.kt            # Main Compose scaffold & state manager
│   │   │   └── MainActivity.kt              # Entry activity & Immersive mode controller
│   │   └── AndroidManifest.xml              # Permissions & activity manifest
│   └── build.gradle.kts                     # App module dependencies & SDK config
├── build.gradle.kts                         # Root build config
├── settings.gradle.kts                      # Gradle settings & repositories
└── README.md
```

---

## 🚀 Getting Started

### Prerequisites

- **Android Studio:** Iguana (2023.2.1) or newer recommended.
- **JDK:** Version 17.
- **Android SDK:** API Level 26 (Android 8.0) or higher.

### Building & Running

1. Clone or download the repository.
2. Open the project folder in **Android Studio**.
3. Allow Gradle sync to download dependencies (`Markwon`, `Compose Material3`, `DocumentFile`).
4. Connect an Android device or launch an emulator (API 26+).
5. Click **Run** (`Shift + F10`) to launch the application.

---

## 📖 Usage Guide

1. **Opening Files / Folders:**
   - Tap **Open Directory Tree** on the home screen to grant access to a folder containing Markdown files.
   - Tap **Open Single Markdown File** to read an individual document directly.
2. **Navigating Files:**
   - Tap the top-left **Menu** button to slide out the **File Explorer** drawer.
   - Tap any folder to expand/collapse subdirectories. Tap a `.md` file to open it immediately.
3. **Adjusting Settings:**
   - Tap the top-right **Settings** gear to adjust font size (12sp–32sp), toggle Dark Mode, or toggle Immersive Fullscreen.

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
