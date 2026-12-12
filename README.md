# external-ip

Simple application to display IP addresses in form that you can copy&paste them.

This simple application will show your IP addresses(default local & external). It will show them in text box from where you can copy&paste easily for different purposes.

# Build

## Build requirements

- Android SDK (platform 36)
- JDK 17 or 21

## Build process

```
git clone https://github.com/kost/external-ip/
cd external-ip
echo sdk.dir=$HOME/Android/Sdk > local.properties
./gradlew assembleDebug      # debug APK
./gradlew bundleRelease      # release AAB for Google Play
```

For a signed release, put these in `~/.gradle/gradle.properties`:

```
EXTERNALIP_STORE_FILE=/path/to/upload-key.jks
EXTERNALIP_STORE_PASSWORD=...
EXTERNALIP_KEY_ALIAS=...
EXTERNALIP_KEY_PASSWORD=...
```

# Donate

BTC: 1pafmH6QqRXfmVef3RGJcDiD9AMjxrzfX

LTC: LecEdQxBhR4kPJENejpPDBWev38j5G9qfy

[![Flattr this git repo](http://api.flattr.com/button/flattr-badge-large.png)](https://flattr.com/submit/auto?user_id=kost&url=https://github.com/kost/external-ip&title=External%20IP&language=&tags=github&category=software) 

# Changes

Changes in 3.0:
- target Android 16 (API 36), min Android 5.0 (API 21)
- Gradle build (Ant/Eclipse removed)
- HttpURLConnection instead of removed Apache HttpClient, HTTPS IP providers
- edge-to-edge support, modern clipboard API

Changes in 2.3:
- make http request as background task
- introduce ant build support

Changes since last version: 
- ability to enter custom external URL to get IP
- ability to choose different IP providers

Other changes: 
- ability to display your IP address on the interface as well

# History

It was originally hosted on code.google.com using Mercurial at:
GPL: http://code.google.com/p/external-ip/

But it was automatically exported 15th of March, 2015 to github:
Automatically exported from code.google.com/p/external-ip
