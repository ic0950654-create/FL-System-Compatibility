# Architecture and implementation plan

## Current scaffold

The first screen reads only public device fields from Android's `Build` API:
manufacturer, model, device codename, Android release, and SDK level.

## Planned components

- **DeviceInfo:** public OS and hardware identity fields.
- **PermissionDiagnostics:** explain permissions declared by this app and relevant Android permission behavior. No attempt to grant permissions silently.
- **CompatibilityGuide:** explain supported Android versions and known platform limitations.
- **KnoxGuide:** provide documented compatibility guidance. Do not claim to inspect Secure Folder internals unless Samsung provides a supported API for that exact data.
- **FamilyLinkGuide:** explain user-visible management restrictions and legitimate settings/support paths. No evasion or restriction modification.
- **ReportExporter:** create a local report only after the user explicitly requests export.

## Technical constraints

Android package visibility is restricted. The app will not request broad package enumeration unless a clearly justified, policy-compliant feature is designed later. A normal app cannot acquire system privileges by changing its name, manifest metadata, or displayed category.

## Build validation

This scaffold has not yet been compiled. Validate Gradle sync and build in Android Studio before treating it as installable.
