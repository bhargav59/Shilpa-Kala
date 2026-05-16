# Shilpa-Kala Showcase 🪨🎨

**A premium digital gallery for traditional Indian stone and wood carvers (Shilpis)**

> Ancient Art · Modern Gallery

## Features

- 📸 **Artist Portfolio** — Staggered grid gallery of 22 curated sculptures
- 🔍 **Pinch-to-Zoom** — Inspect intricate carving details at up to 5× magnification
- 📅 **Creation Timeline** — Step-by-step journey from raw stone to finished masterpiece
- 📖 **Heritage Stories** — Rich content on Hoysala, Dravidian, and Chalukyan carving traditions
- 💬 **WhatsApp Enquiry** — One-tap inquiry with pre-formatted message including Product ID

## Tech Stack

| Component | Technology |
|---|---|
| Language | Kotlin 2.0 |
| UI | Jetpack Compose + Material 3 |
| Navigation | Type-safe Navigation with KotlinX Serialization |
| Images | Glide Compose |
| Architecture | MVVM (Single-Activity) |
| Min SDK | 26 (Android 8.0) |

## Getting Started

### Prerequisites
- **Android Studio** Ladybug (2024.2.1) or newer
- **JDK 17**

### Setup
1. Open the `ShilpaKalaShowcase` folder in Android Studio
2. Let Gradle sync complete
3. Update `AppConstants.ARTISAN_PHONE` in `util/AppConstants.kt` with the real phone number
4. Run on a device or emulator

### Running Tests
```bash
./gradlew test
```

## Project Structure

```
com.shilpakala.showcase/
├── MainActivity.kt              # Single-activity entry
├── ShilpaKalaApp.kt             # Root composable + NavHost
├── navigation/                  # Type-safe route definitions
├── data/
│   ├── model/                   # Sculpture, TimelineStep, HeritageStyle
│   └── repository/              # Sample data (22 sculptures)
├── ui/
│   ├── theme/                   # Premium dark gallery theme
│   ├── components/              # Reusable composables
│   └── screens/                 # Home, Detail, Timeline, Heritage
└── util/                        # WhatsApp helper, constants
```

## Configuration

Edit `util/AppConstants.kt` to set:
- `ARTISAN_PHONE` — WhatsApp number in international format (e.g., `"919876543210"`)

## License

Built with 🙏 for the master carvers of Shivarapatna.
