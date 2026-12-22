# Safety and scope

This project is a diagnostic and compatibility helper, not a Family Link bypass utility.

Allowed scope:
- Read ordinary public Android device information.
- Explain app permissions and compatibility in ways available to normal apps.
- Provide official, user-authorized troubleshooting guidance.
- Export a transparent diagnostic report at the user's request.

Out of scope:
- Hiding the app from a parent or guardian.
- Falsifying system-app status, signatures, package identity, or device-management state.
- Disabling or evading Family Link, downtime, parental approval, or administrator controls.
- Breaking into Secure Folder or reading protected Knox data.

A manifest flag such as `android:systemApp` is not a mechanism for granting system status. Android privilege depends on platform signing, installation location, privileged allowlists, and OS enforcement.
