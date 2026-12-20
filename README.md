# AI Smart Study Planner

> User-centered study planning for Android.

**Mobile App Development · Theory Assignment 03 · Fall 2026**

## Academic report

[Read Assignment 03 — UX/UI in AI-Based Android Apps](Assignment-03-UX-UI-AI-Android-Apps.pdf)

## Overview

A Kotlin and Jetpack Compose prototype inspired by the assignment's two conceptual wireframes.

## Prototype features

- Home dashboard with completion tracking
- Subject, exam date and available hours input
- Local rule-based allocation of study minutes across subjects
- Review, adjust, discard and save a draft schedule
- Device speech recognition for subject input, where supported
- Offline schedule persistence and confirmed deletion
- Material 3 interface with four navigation destinations

## Technology

Kotlin, Jetpack Compose, Material 3, Android SharedPreferences, Android speech recognition.

## Run locally

1. Clone this repository and open it in Android Studio.
2. Use JDK 17, Android SDK 35 and Gradle 8.9 (a local Gradle installation is required because wrapper files are not included).
3. Sync Gradle and run the app on an Android device or emulator (API 23+).

## Limitations and status

Source code is provided but has not yet been compiled or tested on a device. The scheduler divides daily time equally; exam date is validated but does not yet influence prioritization. No trained AI model or external AI API is used. Adaptive reminders, deadline-aware scheduling and automatic rescheduling remain future work. The assignment wireframes are conceptual, not screenshots of the implementation.
