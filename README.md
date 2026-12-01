<div align="center">

<img src="docs/images/icon.png" width="96" alt="Checker icon">

# Checker

**A Liquid Glass subscription, recurring-bill calendar, and FX-aware reminder app for Android**

Java · Android 8.0+ · AGSL Liquid Glass · Exchange Rate Sync · SAF Sync

[![Latest release](https://img.shields.io/github/v/release/Bundelldebug/checker-android?label=latest)](https://github.com/Bundelldebug/checker-android/releases/latest)
[![Downloads](https://img.shields.io/github/downloads/Bundelldebug/checker-android/total)](https://github.com/Bundelldebug/checker-android/releases)
[![License](https://img.shields.io/github/license/Bundelldebug/checker-android)](LICENSE)

[**Download APK**](https://github.com/Bundelldebug/checker-android/releases/latest) · [All releases](https://github.com/Bundelldebug/checker-android/releases) · [한국어](README-ko.md)

<table>
<tr>
<td width="25%"><img src="docs/images/phone-home.png" alt="Checker home"></td>
<td width="25%"><img src="docs/images/phone-calendar.png" alt="Billing calendar"></td>
<td width="25%"><img src="docs/images/phone-stats.png" alt="Spending analytics"></td>
<td width="25%"><img src="docs/images/foldable-dark.png" alt="Foldable dark mode"></td>
</tr>
<tr>
<td align="center">Home &amp; FX summary</td>
<td align="center">Calendar schedule</td>
<td align="center">6-month analytics</td>
<td align="center">Foldable dark layout</td>
</tr>
</table>

</div>

> These captures are rendered from the Robolectric UI test suite using sample subscription entries (`Netflix`, `Spotify`, `ChatGPT Plus`, etc.). Live alarm delivery and home-screen widget placement have not been verified on physical devices.

## Contents

[Features](#features) · [Home-screen Widget](#home-screen-widget) · [Install](#install) · [Privacy and network](#privacy-and-network) · [Known limits](#known-limits) · [Build](#build)

## Features

- **Flexible Billing Cycles & Currencies**: Supports monthly, yearly, weekly, and custom N-day intervals (`KRW`, `USD`, `JPY`, `EUR`), with automatic exchange-rate fetching (`USD` / `JPY` / `EUR` -> `KRW`).
- **Monthly Calendar & Analytics**: Visualizes due dates on a monthly dot calendar alongside a 6-month projected spend chart and category breakdown.
- **Notifications & SAF Sync**: Exact billing reminders via `AlarmManager` and JSON backup/auto-sync via Android's Storage Access Framework (`SAF`) with strict import bounds.
- **Adaptive Liquid Glass UI**: Floating pill dock (with draggable refractive lens), foldable rail layout, and tablet collapsible sidebar ([preview](docs/images/tablet-sidebar.png)).

## Home-screen Widget

<table>
<tr>
<td width="50%"><img src="docs/images/widget-checker-light.png" alt="Checker Clear Liquid Glass widget light"></td>
<td width="50%"><img src="docs/images/widget-checker-dark.png" alt="Checker Clear Liquid Glass widget dark"></td>
</tr>
<tr>
<td align="center">Clear Liquid Glass Widget (Light)</td>
<td align="center">Clear Liquid Glass Widget (Dark)</td>
</tr>
</table>

Displays monthly total spend, upcoming due dates with D-day badges, and one-tap subscription details right from the home screen.

## Install

**Requires:** Android 8.0 (API 26) or newer

1. Download `Checker_Android.apk` from the [latest release](https://github.com/Bundelldebug/checker-android/releases/latest) (or install via **State**).
2. Allow installing from your browser or file manager when prompted.

> **Self-signed APK.** Play Protect may ask you to confirm installation because the APK is signed with the project's own key.

## Privacy and network

- **Local-first storage**: Subscription items and payment records stay on your device or your own chosen SAF sync folder.
- **Network use**: Connects only over HTTPS to fetch live exchange rates (`256 KB` cap, redirects blocked). `allowBackup` is disabled and `network_security_config` enforces HTTPS.

## Known limits

- Verified on host Robolectric tests (`OK (7 tests)`); **physical device alarms, SAF cloud sync providers, and launcher widgets are not yet verified on real hardware**.
- Report bugs or feedback in [Issues](https://github.com/Bundelldebug/checker-android/issues).

## Build

Requires JDK 21 and Android SDK Build-Tools 35 (`aapt2`, `d8`, `zipalign`, `apksigner`).

```powershell
powershell -ExecutionPolicy Bypass -File build.ps1
```

Outputs `dist/Checker_Android.apk`.

## License

[MIT License](LICENSE)

An independent open-source project, not affiliated with Samsung Electronics, Apple Inc., or any subscription service shown in sample screenshots.
