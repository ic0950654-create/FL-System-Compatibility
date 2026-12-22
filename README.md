# FL System Compatibility

A transparent Android diagnostic app for understanding device information and compatibility considerations around Samsung Knox / Secure Folder and Family Link-managed devices.

## Project status

**Stage:** Initial Android app scaffold + automated debug build workflow  
**Implementation status:** Source files and CI workflow committed. The first GitHub Actions build must still run successfully, and the APK must be tested on a physical device before release.

## What this project does

- Displays basic Android device and OS information available to an ordinary app.
- Explains compatibility and management limitations in plain language.
- Provides a place for user-initiated diagnostic reports.
- Documents which information Android does not expose to ordinary third-party apps.

## What this project will not do

- Disguise an app as a system app or alter its identity to gain privileges.
- Bypass, disable, or evade Google Family Link, downtime, guardian approval, or device-management controls.
- Access Secure Folder contents or private Knox state without an authorized Samsung-supported API.

Changing an app label or manifest flag does not grant system signing, privileged permissions, or trusted system status.

## Build locally

Requirements: Android Studio, JDK 17, Android SDK Platform 35, and Gradle 8.9.

From the repository root:

```bash
gradle --no-daemon assembleDebug
```

The debug APK is generated at:

```
app/build/outputs/apk/debug/app-debug.apk
```

## Automated build

GitHub Actions runs a debug build on pushes and pull requests to `main`, and can also be started manually from the Actions tab. The generated APK is uploaded as a workflow artifact.

## Planned modules

1. Device information
2. Publicly available app / permission diagnostics (within Android visibility limits)
3. Knox and Secure Folder compatibility notes
4. Family Link / managed-device guidance (non-evasive)
5. Exportable diagnostic report

Research notes: [Secure Folder and Family Link](docs/RESEARCH_SECURE_FOLDER_FAMILY_LINK.md).\n\nSee [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md) and [docs/SAFETY.md](docs/SAFETY.md).
