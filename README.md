# QRShow

QRShow is a lightweight Android app that converts shared text into a QR code and displays it on screen.

The app is designed to be:

- **Lightweight**
- **Offline**
- **Minimal in permissions**
- Simple to use through Android's **Share** menu
- Based on the well-known open-source **ZXing** QR code library

## Android workaround for the QR text-sharing workflow

QRShow is the **Android workaround** for the workflow described in my LinkedIn article:

**[One-Way Sharing: Rethinking Short Data Transfers from First Principles](https://www.linkedin.com/pulse/one-way-sharing-rethinking-short-data-transfers-from-first-amirian-phkse/)**

The original workflow makes it possible to quickly turn text from the clipboard into a QR code, which is 
particularly useful when transferring text between devices without relying on cloud services or direct 
network connectivity.

On macOS and Linux, the workflow can use command-line tools such as `qrencode` directly. Windows 
requires a different approach because of the way `cmd.exe` handles Unicode and clipboard text.

Android has its own limitation: instead of relying on a command-line environment, QRShow integrates the 
QR-generation step directly into a small Android application. You simply use **Share → QRShow** with 
any text, and the app immediately generates and displays the QR code.

The result is essentially the same workflow adapted to Android.

## Features

- Receive text through Android's standard **Share** mechanism
- Generate QR codes completely offline
- Display the generated QR code immediately
- No account or Internet connection required
- Noexit
- cd permissions
- Minimal dependencies

## Building

The project uses the Gradle and Android Gradle Plugin versions used by the target development 
environment.

To build a release APK:

```bash
./gradlew assembleRelease
