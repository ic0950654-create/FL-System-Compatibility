# FL System Compatibility

A transparent Android diagnostic app for understanding device information and compatibility considerations around Samsung Knox / Secure Folder and Family Link-managed devices.

## Project status

**Stage:** Initial scaffold  
**Implementation status:** Source scaffold committed; not yet built or tested on a physical device.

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

## Build

Open this project in Android Studio, allow Gradle sync, then run the `app` configuration on an Android device or emulator.

## Planned modules

1. Device information
2. Publicly available app / permission diagnostics (within Android visibility limits)
3. Knox and Secure Folder compatibility notes
4. Family Link / managed-device guidance (non-evasive)
5. Exportable diagnostic report

See [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md) and [docs/SAFETY.md](docs/SAFETY.md).
