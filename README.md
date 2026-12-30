<img src="screenshots/icon-512.png" width="96" alt="">

# Home

A plain, quiet home screen, with a handful of words on it and little else. For the [Mudita Kompakt](https://mudita.com/products/kompakt/) and other E Ink devices with Android 10 or later.

| | | | |
|---|---|---|---|
| ![Home](screenshots/1-home.png) | ![Lines on home](screenshots/2-home-lines.png) | ![Settings](screenshots/3-settings.png) | ![Your apps](screenshots/4-your-apps.png) |

## Features

- **Words, not icons:** your apps as a short list, with folders in the drawer.
- **Lines on home:** today's events, the weather and what is unread, from [Glance](https://github.com/wanderwildwood/hitome).
- **Your apps:** the apps made to go with it, by group, to install and update from one place.
- **One Nextcloud account:** sign in once, and the apps that use Nextcloud can share it.
- **Dark mode:** on MuditaOS, one switch turns Home and its family of apps dark.
- **E-ink mode per app,** on MuditaOS 2.0 and later.
- **Everything inkOS does:** gestures, themes, widgets and backups still work, and a backup from inkOS restores here.

Everything it does, in detail: [the guide](GUIDE.md), and inkOS's own [documentation](DOCUMENTATION.md).

## Good to know

Home and inkOS are two separate apps and can sit side by side. On Android 13 or later, an app installed from a file may find its accessibility and notification switches grayed out: open App info, tap ⋮, then **Allow restricted settings**.

## Install

Download [iori.apk](https://github.com/wanderwildwood/iori/releases/latest/download/iori.apk) and open it on the phone. For updates, use [Obtainium](https://github.com/ImranR98/Obtainium).

## Privacy

No account, no ads and no tracking. It goes online only for the list of apps, the ones you ask it to install, and the Nextcloud you sign in to. The full list is in the [privacy policy](PRIVACY.md).

## Building

```
./gradlew assembleRelease
```

Needs JDK 17 or newer. The signing key is read from `KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS` and `KEY_PASSWORD`; without them, the APK comes out unsigned. What differs from inkOS is listed in [IORI.md](IORI.md).

## Credits and license

A fork of [inkOS](https://github.com/gezimos/inkos) by [gezimos](https://github.com/gezimos), and nearly all of it is inkOS. inkOS came from [mLauncher](https://github.com/DroidWorksStudio/mLauncher), itself from [Olauncher](https://github.com/tanujnotes/Olauncher). The lock-screen music follows gezimos's [Katapult](https://github.com/gezimos/Katapult), and the scrollbar is from Mudita's [MMD](https://github.com/mudita/MMD). Fonts and pictures are in [CREDITS.md](CREDITS.md); inkOS's own page is kept [here](docs/README-inkOS.md).

[GPL-3.0](LICENSE). Questions and ideas: [Discord](https://discord.gg/UMW8yJg7dQ).
