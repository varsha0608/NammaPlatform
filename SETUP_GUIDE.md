# 🚂 ನಮ್ಮ ಪ್ಲಾಟ್‌ಫಾರ್ಮ್ — Setup & Run Guide

## ✅ Prerequisites

| Tool | Version | Download |
|------|---------|----------|
| Android Studio | Hedgehog 2023.1.1 or later | [Download](https://developer.android.com/studio) |
| JDK | 17 (bundled with AS) | Included |
| Android SDK | API 34 (Android 14) | Via SDK Manager |
| Min Device | API 24 (Android 7.0) | — |

---

## 📦 Step 1 — Open Project

1. Unzip `NammaPlatform.zip`
2. Open **Android Studio**
3. Click **"Open"** → select the `NammaPlatform2` folder
4. Wait for **Gradle Sync** to complete (first time ~2–3 min)

---

## 🔧 Step 2 — SDK Setup (if needed)

If you see "SDK not found":
1. **Tools → SDK Manager**
2. Install **Android 14 (API 34)**
3. Click **Apply → OK**

---

## ▶️ Step 3 — Run the App

### On Emulator:
1. **Tools → Device Manager → Create Device**
2. Choose **Pixel 6** → **API 34**
3. Press **▶ Run** (Shift+F10)

### On Real Android Device:
1. Enable **Developer Options** on phone:
   - Settings → About Phone → tap "Build Number" 7 times
2. Enable **USB Debugging**
3. Connect via USB
4. Select device in Android Studio → Press **▶ Run**

---

## 🔊 Step 4 — Enable Kannada Voice (TTS)

For real Kannada audio on your device:

1. **Settings → General Management → Text-to-Speech**
2. Set engine to **Google Text-to-Speech**
3. Tap **Settings (gear icon)** → **Install voice data**
4. Find **Kannada (India)** → Download

> **Note:** If Kannada TTS is unavailable, the app automatically falls back to Hindi TTS, which still reads Kannada script.

---

## 🏗️ Project Structure

```
NammaPlatform2/
├── app/src/main/
│   ├── java/com/namma/platform/
│   │   ├── model/
│   │   │   └── Models.kt              ← Data classes
│   │   ├── adapter/
│   │   │   ├── StationAdapter.kt      ← Station list
│   │   │   ├── TrainAdapter.kt        ← Train cards
│   │   │   └── CoachAdapter.kt        ← Coach strip
│   │   └── ui/
│   │       ├── splash/SplashActivity.kt
│   │       ├── home/MainActivity.kt   ← Station picker
│   │       └── station/StationActivity.kt ← Train list + TTS
│   └── res/
│       ├── layout/                    ← 6 XML layouts
│       ├── drawable/                  ← 25 shape drawables
│       ├── anim/                      ← 7 animations
│       ├── values/colors.xml          ← Navy/Yellow theme
│       └── raw/trains_data.json       ← All station + train data
```

---

## 🎨 Design Highlights

| Element | Detail |
|---------|--------|
| Primary color | Navy `#0A2463` |
| Accent color | Railway Yellow `#FFD700` |
| Platform badge | Large yellow circle, bold number |
| Coach strip | Color-coded horizontal scroll |
| General coach | Amber + yellow glow border + "ಇಲ್ಲಿ ನಿಲ್ಲಿ" label |
| Status | Green badge (on time) / Red badge (late) |

---

## 📊 Coach Color Legend

| Color | Coach Type | Kannada |
|-------|-----------|---------|
| 🟫 Dark | Engine | ಇಂಜಿನ್ |
| 🟠 Amber + glow | General (target) | ★ ಸಾಮಾನ್ಯ |
| 🟤 Brown | General (other) | ಸಾಮಾ |
| 🔵 Blue | Sleeper | ಸ್ಲೀ |
| 🟢 Green | AC Coach | AC |
| 🟣 Purple | Pantry | PAN |

---

## 🗃️ Adding More Stations

Edit `app/src/main/res/raw/trains_data.json` to add more stations and trains. The JSON structure is:

```json
{
  "stations": [
    {
      "id": "STATION_CODE",
      "name": "English Name",
      "kannada_name": "ಕನ್ನಡ ಹೆಸರು",
      "platforms": 3,
      "trains": [...]
    }
  ]
}
```

---

## 🐛 Troubleshooting

| Issue | Fix |
|-------|-----|
| Gradle sync fails | File → Invalidate Caches → Restart |
| Speak button silent | Install Kannada TTS (see Step 4) |
| Build error on API | Tools → SDK Manager → install API 34 |
| App crashes on start | Check Logcat for "Caused by" line |

---

*Built for Karnataka's rural railway passengers. ನಮ್ಮ ರೈಲ್ವೆ, ನಮ್ಮ ಭಾಷೆ.*
