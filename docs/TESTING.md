# Verification checklist

All device checks below are pending execution.

| Scenario | Expected behavior |
| --- | --- |
| Empty subjects | Validation message |
| Invalid date or hours | Validation message |
| Three subjects and three hours | Three 60-minute sessions |
| Edit draft duration | Updated duration before saving |
| Discard draft | Existing saved schedule unchanged |
| Complete session | Progress increases |
| Restart application | Saved sessions restored |
| Voice service unavailable | Helpful error message |
| Delete schedule | Confirmation before removal |

## Build

Use JDK 17, Android SDK 35 and Gradle 8.9. Run `gradle assembleDebug` from the project root. A Gradle wrapper is not currently included.

Record actual device, API level, build result and test outcomes before marking checks as passed.
