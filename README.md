# AI Smart Study Planner

**A user-centered Android study planning prototype**

![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-7F52FF)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4)
![Android](https://img.shields.io/badge/Android-API%2023%2B-3DDC84)
![Status](https://img.shields.io/badge/Status-Untested%20prototype-lightgrey)

[![Android build](https://github.com/Dev-FarazKhan/AI-Smart-Study-Planner/actions/workflows/android-build.yml/badge.svg)](https://github.com/Dev-FarazKhan/AI-Smart-Study-Planner/actions/workflows/android-build.yml)

[Academic report](Assignment-03-UX-UI-AI-Android-Apps.pdf) · [Architecture](docs/ARCHITECTURE.md) · [Testing checklist](docs/TESTING.md)

## Overview

AI Smart Study Planner explores how accessible interfaces and intelligent scheduling can help students organize their study time. Developed as a practical companion to Mobile App Development Theory Assignment 03, the prototype translates conceptual UX/UI wireframes into a native Android interface.

## Academic documentation

[View Assignment 03 — Understanding and Applying UX/UI in AI-Based Android Apps (PDF)](Assignment-03-UX-UI-AI-Android-Apps.pdf)

## Features

| Module | Prototype functionality |
| --- | --- |
| Home | Study dashboard, session completion and daily progress |
| AI plan setup | Subject input, exam date validation and daily study time |
| Plan review | Rule-based time allocation, duration editing, save and discard |
| Voice input | Device speech recognition, subject to device support |
| Profile | Local data storage and confirmed schedule deletion |

## User journey

```mermaid
flowchart LR
 A[Home] --> B[Enter study details]
 B --> C[Generate draft]
 C --> D[Review and edit]
 D --> E[Save schedule]
 E --> A
```

## UX/UI principles

- **Simplicity:** Focused screens and clear primary actions.
- **Consistency:** Material 3 components and persistent navigation.
- **Feedback:** Input validation, progress indicators and save confirmations.
- **User control:** Editable drafts and explicit deletion confirmation.
- **Accessibility:** Readable labels and standard Android controls; formal accessibility testing is pending.

## Technical architecture

The current prototype uses a single Compose activity with local UI state, a deterministic scheduling rule and SharedPreferences persistence. Speech recognition is delegated to the device's speech service.

```text
AI-Smart-Study-Planner/
├── .github/workflows/android-build.yml
├── docs/
│   ├── ARCHITECTURE.md
│   └── TESTING.md
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       └── java/com/faraz/studyplanner/
│           └── MainActivity.kt
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── Assignment-03-UX-UI-AI-Android-Apps.pdf
└── README.md
```

## Getting started

**Requirements:** Android Studio, JDK 17, Android SDK 35, Gradle 8.9 and an emulator or device running API 23 or later.

```bash
git clone https://github.com/Dev-FarazKhan/AI-Smart-Study-Planner.git
cd AI-Smart-Study-Planner
gradle assembleDebug
```

Open the project in Android Studio, sync Gradle and select a device to run it. A local Gradle installation is required because wrapper files are not included.

## Continuous integration

GitHub Actions is configured to build the debug APK on pushes and pull requests targeting main (and on manual dispatch). A successful run publishes the debug APK as a workflow artifact. Check the Actions tab for actual results; configuration alone does not establish a passing build.

## Development roadmap

- [x] Academic report and conceptual wireframes
- [x] Initial Compose source implementation
- [x] Local scheduling and persistence code
- [ ] Build verification and device testing
- [ ] Deadline-aware prioritization and adaptive reminders
- [ ] Automated tests and verified application screenshots

## Project limitations

This is an academic prototype, not a production-ready AI application. Scheduling currently divides available time equally among subjects; the exam date is validated but does not affect allocation. No trained AI model or external AI API is integrated. Source code has not yet been compiled or device-tested. The PDF contains conceptual wireframes rather than implementation screenshots.

## Author

**Muhammad Faraz Khan**  
BS Computer Science · Semester 5 · Fall 2026  
Mobile App Development — Theory Assignment 03  
[GitHub profile](https://github.com/Dev-FarazKhan)
