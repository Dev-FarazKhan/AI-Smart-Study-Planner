# Architecture

## Current implementation

The prototype uses a single Android activity hosting a Material 3 Compose interface. Compose state controls navigation and draft editing. SharedPreferences stores serialized study sessions locally.

## Data flow

Subject input and daily study duration → validation → deterministic allocation → editable draft → explicit save → local persistence.

## Privacy

No application-managed remote AI service is used. Device speech recognition may process audio according to the installed speech provider's policies. Saved sessions can be deleted from Profile.

## Evolution

Separate the scheduling domain, persistence layer and UI state into independently testable modules. Introduce deadline-aware allocation, accessibility verification and automated tests before claiming production readiness.
