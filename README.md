# 📝 Android Native Markdown & KaTeX Reader

A modern, high-performance **Native Android Markdown & KaTeX LaTeX Reader** built with **Kotlin**, **Jetpack Compose**, **Storage Access Framework (SAF)**, and **Markwon** targeting **Android 8.0 (API Level 26)** and above.

---

## ✨ Features

- **🚀 Native Rendering (Zero WebViews):** Powered by Markwon (`io.noties.markwon`) and `JLatexMath` for fast rendering, instant scrolling, and extremely low memory footprint.
- **📐 Inline & Block KaTeX LaTeX:** Full support for mathematical formulas, vector calculus, and Maxwell's equations (e.g. `$$ E = mc^2 $$`, `$ \phi $`, `\( \nabla \cdot \mathbf{E} = \frac{\rho}{\varepsilon_0} \)`).
- **📂 Storage Access Framework (SAF):** Recursively open entire folder trees like VS Code or single Markdown documents securely via Android `DocumentFile`.
- **📱 Immersive Fullscreen Mode:** Automatic status and navigation bar hiding with transient swipe-to-show gestures (`WindowInsetsControllerCompat` & `FLAG_FULLSCREEN`).
- **🗂️ Collapsible File Explorer:** Left-side panel drawer with nested folder tree navigation, search/expand states, and visual file type indicators.
- **⚙️ Viewer Customization Panel:** Right-side panel drawer with:
  - Dark Mode / Light Mode toggle (Dark Slate vs. Snow White).
  - Font scaling slider (12sp to 32sp).
  - Immersive mode toggle.
  - Manual screen orientation override (Auto / Portrait / Landscape).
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
  - `io.noties.markwon:ext-tables:4.6.2`
  - `io.noties.markwon:ext-strikethrough:4.6.2`
  - `io.noties.markwon:ext-tasklist:4.6.2`
- **File System Access:** `androidx.documentfile:documentfile:1.0.1` (SAF)

---

## 📁 Project Structure

```
Markdown Reader/
├── .github/
│   └── workflows/
│       └── release.yml              # GitHub Action for automatic APK build & release
├── app/
│   ├── src/main/
│   │   ├── java/com/example/markdownreader/
│   │   │   ├── model/
│   │   │   │   └── FileNode.kt             # Data model for folder tree nodes
│   │   │   ├── service/
│   │   │   │   ├── DocumentTreeParser.kt    # Async SAF tree crawler & content reader
│   │   │   │   ├── MarkdownMathPreprocessor.kt # KaTeX math delimiter normalizer
│   │   │   │   └── RecentStorageManager.kt # Persists recent items with SAF permissions
│   │   │   ├── ui/
│   │   │   │   ├── components/
│   │   │   │   │   ├── HomeScreenWelcome.kt  # Empty state welcome screen with Recents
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
├── build.sh / build.bat                     # Build scripts for debug APK
├── compile.sh / compile.bat                 # Source compilation scripts
├── run.sh / run.bat                         # Build, install & launch scripts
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
2. Open the project folder in **Android Studio** or terminal.
3. Run `./build.sh` (or `build.bat` on Windows) to generate the APK.
4. Run `./run.sh` (or `run.bat` on Windows) to build, install, and launch the application on a connected Android device.

---

## 🤖 Continuous Integration & Releases

This project includes a **GitHub Actions** workflow ([`.github/workflows/release.yml`](file:///.github/workflows/release.yml)) that automatically:
- Builds the debug APK (`app-debug.apk`) on every push to `main`.
- Automatically publishes a new **GitHub Release** with the compiled `.apk` attached whenever a release tag (e.g. `v1.0.0`) is pushed to GitHub.

---

## 👤 Author & Publisher

- **Name:** Anum Hosen
- **Email:** [anumhosen@gmail.com](mailto:anumhosen@gmail.com)
- **GitHub:** [@anumhosen](https://github.com/anumhosen)

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
