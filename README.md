<div align="center">

# 🎵 MusicPlayerAndroid

**A native Android music player exploring core mobile development fundamentals**

[![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?style=flat&logo=android&logoColor=white)](https://developer.android.com)
[![Language](https://img.shields.io/badge/Language-Kotlin%20%2F%20Java-7F52FF?style=flat&logo=kotlin&logoColor=white)](https://kotlinlang.org)
[![IDE](https://img.shields.io/badge/IDE-Android_Studio-3DDC84?style=flat&logo=androidstudio&logoColor=white)](https://developer.android.com/studio)
[![License](https://img.shields.io/badge/License-MIT-lightgrey?style=flat)](LICENSE)

> A clean and practical Android music player built to explore media playback, local file handling, background services, and Android lifecycle management.

</div>

---

## 📱 Overview

**MusicPlayerAndroid** lets users browse and play music directly from their device storage through a simple, intuitive interface.

The project was built as a hands-on deep dive into Android's core audio and UI APIs — covering everything from `MediaPlayer` management and background `Service` architecture to notification controls and runtime permissions.

---

## ✨ Features

- 🎵 Browse local audio files from device storage
- ▶️ Play, pause, skip to next and previous tracks
- ⏩ Seek within the current track
- 🕐 Display song duration and real-time playback progress
- 🏷️ Show current song title and metadata
- 🔔 Background playback with notification controls
- 📱 Responsive and intuitive Android UI
- 🔐 Runtime permission handling (storage / media access)

---

## 🛠️ Tech Stack

| Component | Technology |
|-----------|-----------|
| Language | Kotlin / Java |
| Platform | Android (Android Studio) |
| Media Playback | `MediaPlayer` API |
| Background | `Service` + `Foreground Service` |
| Notifications | `NotificationCompat`, `MediaSession` |
| UI | `RecyclerView`, XML Layouts |
| Build | Gradle |

---

## 🏗️ Project Structure

```
app/src/main/
├── activities/        # Main screens and user interaction
├── adapter/           # RecyclerView adapter for song list
├── model/             # Music data model (Song, Metadata)
├── service/           # Background playback service
└── utils/             # Helper methods and reusable logic
```

---

## 🔑 Key Technical Challenges

**Background Playback with Foreground Service**
Music continues playing when the app goes to background, managed through a `ForegroundService` with a persistent `MediaStyle` notification — including transport controls (play/pause/skip).

**Runtime Permissions**
Handles `READ_EXTERNAL_STORAGE` / `READ_MEDIA_AUDIO` permissions with proper rationale dialogs and fallback for denied cases across Android 10+.

**Lifecycle Management**
Audio focus, `MediaPlayer` resource release, and UI state are properly synchronized with the Activity and Service lifecycle to prevent memory leaks and audio glitches.

---

## 📸 Screenshots

| Home Screen | Now Playing |
|:-----------:|:-----------:|
| ![Home](screenshots/home.png) | ![Player](screenshots/player.png) |

> _Add your screenshots to the `screenshots/` folder and they will appear here._

---

## 🗺️ Roadmap

- [ ] Migrate to `ExoPlayer` / `Media3` for richer playback control
- [ ] Add playlist creation and management
- [ ] Equalizer integration
- [ ] MVVM architecture refactor
- [ ] Unit tests for playback logic

---

## 👩‍💻 Author

**Meriem Bembli** — Mobile Application & Full-Stack Developer

[![Portfolio](https://img.shields.io/badge/Portfolio-portfoliomeriembembli.vercel.app-000000?style=flat&logo=vercel)](https://portfoliomeriembembli.vercel.app)
[![GitHub](https://img.shields.io/badge/GitHub-meriembembli-181717?style=flat&logo=github)](https://github.com/meriembembli)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Meriem_Bembli-0A66C2?style=flat&logo=linkedin)](https://www.linkedin.com/in/meriem-bembli-b8a891222/)

---

## 📄 License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.

---

<div align="center">
  <sub>Built with ❤️ to master Android core fundamentals</sub>
</div>
