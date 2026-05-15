# 🚂 ನಮ್ಮ ಪ್ಲಾಟ್‌ಫಾರ್ಮ್ — Namma Platform

> **Kannada-first railway assistant for rural Karnataka passengers**

![Android](https://img.shields.io/badge/Platform-Android-3DDC84?style=flat&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Language-Kotlin-7F52FF?style=flat&logo=kotlin&logoColor=white)
![API](https://img.shields.io/badge/Min%20API-24-blue?style=flat)
![TTS](https://img.shields.io/badge/TTS-Kannada%20kn--IN-orange?style=flat)
![Offline](https://img.shields.io/badge/Works-Offline-059669?style=flat)
![License](https://img.shields.io/badge/License-MIT-yellow?style=flat)

---

## 📖 About the Project

At small railway stations across Karnataka, train announcements are either inaudible, missing, or delivered only in English and Hindi. For elderly passengers, first-time travellers, and rural citizens who speak only Kannada, this creates a real problem every single time they travel — they don't know which platform their train is arriving at, and they don't know where to stand so the General coach stops in front of them.

**Namma Platform** solves this with three simple things — all in Kannada:

- 🔢 **Platform number** shown in a large, bold yellow badge — visible even in sunlight
- 🚃 **Visual coach strip** — a scrollable, colour-coded layout of the entire train so you know exactly where to stand
- 🔊 **Kannada audio announcement** — tap one button and hear the full arrival announcement spoken aloud in Kannada

No English required. No internet required. No confusion.

---


## ✨ Features

| Feature | Description |
|---|---|
| 🔍 **Kannada Station Search** | Type or tap your station name — search works in both Kannada and English |
| 🚉 **Next 3 Trains Only** | Shows only the next 3 upcoming trains — no clutter, no confusion |
| 🟡 **Platform Badge** | Large yellow circle with the platform number — readable at a glance |
| 🚃 **Coach Layout Strip** | Horizontal scrollable strip showing every coach in sequence — amber glow marks the General coach with a "▼ ಇಲ್ಲಿ ನಿಲ್ಲಿ" (Stand Here) marker |
| 🔊 **Kannada TTS** | Full arrival announcement spoken aloud in Kannada at 0.85× rate for elderly users |
| ✅ **Train Status** | Green "ಸಮಯಕ್ಕೆ ಸರಿ" (On Time) or Red "ತಡ" (Late) badge on every train card |
| 📴 **Fully Offline** | All data stored in a local JSON file — works with zero internet connectivity |
| 🔊 **Auto Volume** | Automatically raises media volume if muted when speaker button is tapped |

---

## 🎨 Coach Colour Legend

| Colour | Coach Type | Kannada |
|---|---|---|
| ⬛ Dark Grey | Engine / EOG | ಇಂಜಿನ್ |
| 🟠 Amber + Glow | General Coach (target — stand here) | ★ ಸಾಮಾನ್ಯ |
| 🟤 Brown | General Coach (other) | ಸಾಮಾ |
| 🔵 Blue | Sleeper | ಸ್ಲೀಪರ್ |
| 🟢 Green | AC Coach | AC |

---

## 🏗️ Tech Stack

```
Language        →  Kotlin
UI              →  Android XML Layouts + ViewBinding
Text-to-Speech  →  Android TTS API  (kn-IN → hi-IN → en fallback)
Coach Strip     →  RecyclerView  (Horizontal LinearLayoutManager)
Data            →  Local JSON + Gson  (fully offline)
UI Components   →  Material Design Components (Cards, Badges)
Animations      →  Android Anim XML  (slide transitions)
Min SDK         →  API 24  (Android 7.0)
Target SDK      →  API 34  (Android 14)
```

---

## 📂 Project Structure

```
NammaPlatform/
├── app/src/main/
│   ├── java/com/namma/platform/
│   │   ├── model/
│   │   │   └── Models.kt               ← Station, Train data classes
│   │   ├── adapter/
│   │   │   ├── StationAdapter.kt       ← Station search dropdown list
│   │   │   ├── TrainAdapter.kt         ← Train cards with TTS button
│   │   │   └── CoachAdapter.kt         ← Horizontal coach strip
│   │   └── ui/
│   │       ├── splash/
│   │       │   └── SplashActivity.kt   ← Animated splash screen
│   │       ├── home/
│   │       │   └── MainActivity.kt     ← Station selector screen
│   │       └── station/
│   │           └── StationActivity.kt  ← Train list + Kannada TTS
│   └── res/
│       ├── layout/                     ← 6 XML layout files
│       ├── drawable/                   ← 25 shape drawables
│       ├── anim/                       ← 7 slide/fade animations
│       ├── values/
│       │   ├── colors.xml              ← Navy + Yellow theme
│       │   ├── strings.xml             ← All Kannada strings
│       │   └── themes.xml              ← App theme
│       └── raw/
│           └── trains_data.json        ← All station + train data
```

---

## 🚀 Getting Started

### Prerequisites

- Android Studio **Hedgehog (2023.1.1)** or later
- Android SDK **API 34**
- Kotlin **1.9.0+**
- JDK **17** (bundled with Android Studio)

### Installation

```bash
# 1. Clone the repository
git clone https://github.com/your-username/NammaPlatform.git

# 2. Open in Android Studio
#    File → Open → select the NammaPlatform folder

# 3. Wait for Gradle sync to complete (~2 minutes first time)

# 4. Run on emulator or device
#    Press Shift + F10  (Windows/Linux)
#    Press Ctrl + R     (Mac)
```

### Enable Kannada Voice (for TTS audio)

On your Android device or emulator:

```
Settings → General Management → Language & Input
→ Text-to-Speech output
→ Google Text-to-Speech (set as preferred engine)
→ Settings gear icon ⚙
→ Install voice data
→ Kannada (India) — ಕನ್ನಡ → Download ⬇
```

> **Note:** If the Kannada voice pack is unavailable, the app automatically falls back to Hindi (`hi-IN`), then English — so you will always hear something.

---

## 📊 Data Coverage

| Station | Code | Platforms | Trains |
|---|---|---|---|
| Yesvantpur Junction | YPR | 6 | 3 |
| Banaswadi | BAND | 2 | 3 |
| Malleswaram | MLND | 2 | 3 |
| Krishnarajapuram | KJM | 3 | 3 |

### Adding More Stations

All data lives in `app/src/main/res/raw/trains_data.json`. To add a new station, simply append a new entry following this structure — no code changes needed:

```json
{
  "id": "STATION_CODE",
  "name": "English Name",
  "kannada_name": "ಕನ್ನಡ ಹೆಸರು",
  "platforms": 4,
  "trains": [
    {
      "train_number": "12345",
      "train_name": "Express Name",
      "kannada_name": "ಎಕ್ಸ್‌ಪ್ರೆಸ್ ಹೆಸರು",
      "destination": "City",
      "kannada_destination": "ನಗರ",
      "platform": 2,
      "arrival_time": "10:30",
      "departure_time": "10:35",
      "status": "On Time",
      "coach_sequence": ["ENG","GEN","GEN","S1","S2","SL","A1","EOG"],
      "general_coach_position": 1,
      "kannada_announcement": "ಗಮನಿಸಿ. ಎಕ್ಸ್‌ಪ್ರೆಸ್ ರೈಲು ಪ್ಲಾಟ್ಫಾರ್ಮ್ ನಂಬರ್ ಎರಡರಲ್ಲಿ ಆಗಮಿಸಲಿದೆ."
    }
  ]
}
```

---

## 🤖 Built With Generative AI

This project was developed using **Claude (Anthropic)** as a Generative AI development partner throughout the full development cycle:

- **Code Generation** — All Kotlin files generated and refined with AI assistance
- **UI Design** — High-contrast Navy/Yellow theme and coach strip layout designed with AI
- **Debugging** — Kannada TTS silent bug diagnosed and fixed with AI (emulator audio server crash, volume handling)
- **Data Creation** — All Kannada train names, destinations and announcement scripts generated with AI
- **Documentation** — README, setup guide and project descriptions written with AI support

> This project is part of **BAI803 — Android App Development using Generative AI** internship at MindMatrix, Dayananda Sagar Academy of Technology & Management.

---

## 🎯 Success Criteria — All Met

- [x] Coach layout visually clear — colour-coded strip with amber glow on General coach
- [x] Kannada audio loud and clear — TTS with kn-IN locale at 0.85× rate
- [x] High-contrast UI — Navy `#0A2463` + Yellow `#FFD700` throughout
- [x] Next 3 trains only — `.take(3)` prevents information overload
- [x] Kannada-first UI — all labels, destinations and announcements in ಕನ್ನಡ

---

## 💡 Impact

> Making Indian Railways accessible to **every Karnataka citizen** — regardless of language, age, or literacy level.

- 🌾 Built for rural passengers at small Karnataka stations
- 👵 Elderly-friendly — large text, audio output, simple 3-step flow
- 🗣️ Non-English speakers can navigate independently for the first time
- 📵 Works offline — no internet needed at the station
- 📈 Scalable — add any Karnataka station by editing one JSON file

---

## 👩‍💻 Author

**Varsha Reddy Chittela**
USN: 1DT22AI006
Department of AIML — Dayananda Sagar Academy of Technology & Management
Internship: MindMatrix | Guide: Mrs. Ruchita Singhania | External: Mr. Tirumal Mutalikdesai

---



<div align="center">

*ನಮ್ಮ ರೈಲ್ವೆ, ನಮ್ಮ ಭಾಷೆ — Our Railway, Our Language* 🚂

**Made with ❤️ for Karnataka's railway passengers**

</div>
