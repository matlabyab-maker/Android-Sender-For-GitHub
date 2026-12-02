# Android Sender For GitHub

Android project for the GitHub repository file-management interface.

## Repository panel

The first panel contains these buttons in one row, in this order:

1. Import Project Folder
2. Replace
3. Load Files and Folders
4. Paste Cut
5. Delete

The panel uses a pale-yellow background. Delete uses pale red. Each button briefly displays a bright-yellow press highlight.

## Folder structure

The project keeps a maximum of three nested directory levels below the project root:

- `app/src/main/`
- `.github/workflows/`

Unused legacy UI files and the duplicate old Java activity have been removed.

## Build

GitHub Actions builds the debug APK with Java 17 and Gradle 8.9. Push events on all branches and manual workflow dispatch are enabled. The workflow verifies the APK and uploads it as an Actions artifact.

The current buttons provide the initial UI and file-picker actions; full GitHub repository operations are not yet connected.
