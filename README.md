<p align="center"><img src="app/src/main/res/drawable-nodpi/logo_mark.png" alt="AnyWare" width="200"></p>

AnyWare is a Fire TV app that finds where a film or show is streaming, including in other countries.

Search for a title and AnyWare shows which of your apps have it. If one of them only has it abroad, AnyWare switches its built-in VPN to that country and opens the app on the title. The VPN uses WireGuard files from your own VPN provider.

It's free and there's no account to make.

## What you get

- One search bar for films and shows. It searches as you type or speak, and shows posters.
- Ways to watch, in order: apps on this TV that have it in your country, apps that have it in a country you've added, then rent, buy or get the app if nothing streams it.
- Opens the title directly when it can, using links from Wikidata or JustWatch. Otherwise it opens the app's search, or the app itself.
- A built-in VPN that checks you really appear to be in the right country, and tries your next config for that country if one fails. Playing something from your own country turns it off again.
- A VPN auto-off timer. 4 hours by default, or 1, 2, 8 hours or off.
- More than one TV. AnyWare TVs on the same Wi-Fi find each other and avoid using the same VPN config at once, which would drop one of them.

Apps it knows: Netflix, Disney+, Prime Video, Apple TV, Max, Hulu, Paramount+, Peacock, BBC iPlayer, Crunchyroll, Tubi and Pluto TV. Prime Video is never offered through the VPN, because its catalogue follows your Amazon account.

## Will it work on my Fire TV?

AnyWare needs Fire OS 7 or newer. To check yours, go to Settings > My Fire TV > About and look at the software version.

Devices that run Vega OS, such as the Fire TV Stick 4K Select (2025), don't run Android apps, so AnyWare can't be installed on them.

AnyWare is built and tested on a Fire TV Stick Lite. Other Fire OS 7 and 8 devices should behave the same, but if something doesn't, please open an issue.

## Set it up

You'll need your Fire TV remote, your phone and a VPN that gives you WireGuard files. Most paid VPNs do.

### 1. Let your Fire TV install AnyWare

1. On the Fire TV, go to Settings > My Fire TV > About, select your device name 7 times until it says you're a developer, then press Back.
2. Go to Settings > My Fire TV > Developer options > Install unknown apps and turn on Downloader. (Get the free Downloader app from the Appstore first if you don't have it.)

### 2. Install AnyWare

1. Open Downloader and type this address:
   `https://github.com/trashh66/AnyWare/releases/latest/download/anyware.apk`
2. Select Install, then Done. Downloader will offer to delete the file. You can.

New versions install over the old one, so you can repeat this to update.

### 3. Turn on search

Search needs a free key from TMDB, the film and TV database AnyWare uses.

1. Make a free account at [themoviedb.org](https://www.themoviedb.org/signup), then go to Settings > API and request a key. Pick "Personal" and fill in anything sensible. You get the key straight away.
2. In AnyWare, open Settings (the gear) > Phone setup. A QR code appears on the TV.
3. Scan it with your phone (your phone needs to be on the same Wi-Fi as the TV).
4. Paste the key into TMDB API key, check your home country and audio language, and select Save.

### 4. Connect your VPN

Find your VPN below and download a WireGuard file for each country you want. Then send the files to the TV from the phone page in step 3.

| Your VPN | What to do |
|---|---|
| Proton VPN | On account.protonvpn.com, go to Downloads > WireGuard configuration. Download a file for each country you want. |
| Mullvad | On mullvad.net, go to Account > WireGuard configuration, pick your countries and download. Unzip it first. |
| Surfshark | On my.surfshark.com, go to VPN > Manual setup > Router > WireGuard. Download a file for each country. |
| PureVPN | In the Member Area, go to Manual Configuration, pick a country, choose WireGuard and download. |
| TorGuard | In the config generator, choose WireGuard, pick a server and generate. TorGuard's files expire, so make new ones if a country stops working. |
| IVPN, Windscribe, AirVPN, PrivadoVPN | Use the WireGuard config generator in your account. |
| Your own WireGuard server abroad | Use its config file. Streaming services rarely block home or rented servers. |

The first time AnyWare uses the VPN, the Fire TV asks you to allow it. Choose OK. If another VPN app is set to Always-on VPN in Android settings, turn that off first.

Tips:

- Get two files per country if you can. If a streaming service blocks one server, or another TV is using it, AnyWare tries the other.
- AnyWare works out which country each file is for. You don't need to rename anything.

## If something isn't working

A title opens, but the app says it isn't available. Streaming services can block VPN servers. Try another server or country.

The phone page won't load. Check your phone is on the same Wi-Fi as the TV, not mobile data, then scan the code again.

Search finds nothing. Check your TMDB key is set. Settings shows it under This TV.

Settings also has a few test screens if you want to dig in: a VPN test that connects to each country in turn, a deep-link test, a data test, the list of streaming apps AnyWare found, and a test report you can download from the phone page.

## Your privacy

- AnyWare has no account, no ads and no tracking.
- VPN files are encrypted with the Android Keystore and stay on your TV.
- The phone page only works on your home Wi-Fi, and only with the code shown on your TV.

## For developers

### Building

You need JDK 17 or newer and the Android SDK with platform `android-37.2`.

```
echo "sdk.dir=/path/to/android-sdk" > local.properties
./gradlew :core:test :app:testDebugUnitTest
./gradlew :app:assembleRelease
```

To build your own TMDB key into the app, set the `TMDB_KEY` environment variable. Don't do this for builds you share, because the key can be pulled out of the app. `ANYWARE_BUILD_NUMBER` sets the version code (default 1), and it has to be at least the installed build's number or the TV refuses the install.

The key for the published APKs isn't in this repo. Without one, builds are signed with your local debug key. To use your own, set `ANYWARE_SIGNING_DIR` to a folder with `release.jks` and a `signing.properties` containing `storePassword` and `keyAlias`. `app/signing.lineage` isn't secret: it lets the current key update copies signed with the older one.

### Project layout

- `app`: the Fire TV UI (Compose for TV), phone setup page, finding other TVs, VPN keep-alive and timer, test screens
- `core`: TMDB, Wikidata, JustWatch and IP-location clients, the list of streaming apps, and picking a config no other TV is using
- `launcher`: finding installed apps and opening deep links
- `vpn`: the WireGuard tunnel and encrypted config store

## Credits

- Film and TV data from [TMDB](https://www.themoviedb.org). This product uses the TMDB API but is not endorsed or certified by TMDB.
- Where-to-watch data via TMDB, powered by [JustWatch](https://www.justwatch.com). Title links come from JustWatch's unofficial API, so they may stop working without notice.
- Streaming IDs from [Wikidata](https://www.wikidata.org).
- [WireGuard](https://www.wireguard.com) tunnel library (Apache 2.0).
- [Lexend](https://github.com/googlefonts/lexend) font (SIL Open Font License).

AnyWare isn't affiliated with Amazon, any VPN provider or any of the streaming services it links to. Using a VPN to reach another country's catalogue may break a streaming service's terms of use.

## Licence

AnyWare is free software, released under the [GNU General Public License v3.0](LICENSE). You can use, change and share it. If you share a changed version, you have to release your source code under the same licence.
