# Privacy Policy for External IP

_Effective date: 12 December 2026_

External IP ("the app") is a small open-source Android utility that shows your
device's external (public) IP address and the IP addresses of its local network
interfaces, so you can copy them. The app is developed by kost
("we", "us"). The source code is available at
<https://github.com/kost/external-ip>.

This policy explains what information the app handles, where that information
goes, and what choices you have.

## Summary

- We do **not** collect, store or receive any personal data. The app has no
  user accounts, analytics, advertising, crash reporting or tracking SDKs.
- To find out your external IP address, the app sends a request to a
  **third-party IP lookup service** that you choose. That service necessarily
  sees your IP address.
- Your settings are stored only on your device.

## Information the app handles

### 1. Your external IP address (sent to a third-party service)

A device cannot learn its own public IP address by itself. To show it, the app
makes an HTTPS request to an IP lookup service when you open the app or tap
**Refresh**. The service replies with the IP address it saw the request come
from, and the app displays it.

As with any internet request, the service receives:

- your public IP address;
- the time of the request;
- the user-agent string `ExternalIP-Android`;
- standard network and TLS connection metadata.

The app does not send any other identifiers, such as your name, email address,
device ID, advertising ID, location or contacts.

The service's reply (your IP address) is shown on screen and kept only in the
app's memory while the app is open.

### 2. Local network interface addresses (stays on your device)

The app reads the IPv4 addresses of your device's network interfaces (for
example Wi-Fi or mobile data) using standard Android APIs and shows them on
screen. These addresses are **not** sent anywhere.

### 3. Settings (stays on your device)

The app stores your settings on your device:

- the IP lookup service you selected;
- the custom URL you entered, if any.

These settings are not sent to us. If Android backup is enabled on your device,
Android may include them in your device backup, under your Google account's
backup settings.

### 4. Clipboard

When you tap **Copy**, the app places the selected IP address on your device's
clipboard. The app does not read the clipboard.

## Third-party IP lookup services

You can choose one of the following services in **Preferences → Remote URL**.
Each service is operated independently of us and handles your IP address under
its own privacy policy. We do not control these services and do not receive
any data from them.

| Service | Operator | Website |
|---|---|---|
| `https://wtfismyip.com/text` (default) | WTFismyIP | <https://wtfismyip.com> |
| `https://icanhazip.com/` | Cloudflare, Inc. | <https://www.cloudflare.com/privacypolicy/> |
| `https://checkip.amazonaws.com/` | Amazon Web Services, Inc. | <https://aws.amazon.com/privacy/> |
| `https://api.ipify.org` | ipify | <https://www.ipify.org> |
| `https://ifconfig.me/ip` | ifconfig.me | <https://ifconfig.me> |

### Custom URL

You may enter your own URL in **Preferences → Custom URL**. In that case your
request, including your IP address, goes to the server you entered. Plain
`http://` URLs are allowed for custom servers, so such requests are **not
encrypted** in transit. You are responsible for choosing a server you trust.

## Permissions

The app requests a single Android permission:

- **Internet** (`android.permission.INTERNET`), which is needed to contact the
  IP lookup service.

## Data sharing and selling

We do not sell, rent or share personal data. The only data that leaves your
device is the request to the IP lookup service you selected, as described
above.

## Data retention and deletion

We hold no data about you, so there is nothing for us to retain or delete. To
remove the settings stored on your device, clear the app's storage in Android
settings or uninstall the app. For any data kept by an IP lookup service, check
that service's privacy policy.

## Security

The built-in IP lookup services are contacted over HTTPS (TLS), so the request
is encrypted in transit.

## Your rights (GDPR and similar laws)

An IP address can be personal data under the EU/UK General Data Protection
Regulation (GDPR) and similar laws. Because we do not receive or process your IP
address, we are not the controller of that data. The IP lookup service you
choose processes it as an independent controller, and you can exercise your
rights (access, deletion, objection and so on) directly with that service. You
can also contact us with any questions, using the details below.

## Children

The app is a general-purpose network utility. It is not directed at children
and does not knowingly collect any data from anyone, including children.

## Changes to this policy

If this policy changes, we will publish the updated version at this location
and update the effective date above.

## Contact

kost

Questions or requests about this policy: open an issue at
<https://github.com/kost/external-ip/issues>.
