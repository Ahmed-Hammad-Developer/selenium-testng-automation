# Selenium TestNG Automation

This Eclipse workspace contains Selenium, TestNG, Maven, Cucumber, database,
Grid, and framework-design examples.

The latest Selenium 4 CDP examples are in
[`SelenuimFeatureLatest`](SelenuimFeatureLatest).

## Latest Selenium 4 Project

`SelenuimFeatureLatest` is a Maven and Eclipse project that demonstrates:

- Chrome DevTools Protocol (CDP)
- HTTP Basic Authentication
- Mobile viewport emulation
- Browser geolocation emulation
- Network request blocking
- Failed network request simulation
- Network URL mocking
- Network request and response logging
- Network speed and latency simulation
- Browser console log capture

For prerequisites, setup, Eclipse instructions, Maven commands, step-by-step
execution, browser/driver compatibility, and example explanations, see
[`SelenuimFeatureLatest/README.md`](SelenuimFeatureLatest/README.md).

## Run the latest Selenium examples

1. Install Java 25 or a compatible JDK.
2. Install Eclipse with Maven support.
3. Install Google Chrome and a matching ChromeDriver.
4. Update `webdriver.chrome.driver` in the Java example you want to run.
5. Import `SelenuimFeatureLatest` as an existing Maven project in Eclipse.
6. Right-click a class in `src/NewFeature` and select
   **Run As > Java Application**.

From the project directory:

```powershell
cd SelenuimFeatureLatest
mvn clean compile
```

## Example classes

| Class | Purpose |
|---|---|
| `BasicAuthentication` | Handles HTTP Basic Authentication |
| `CdpCommandsTest` | Sends a raw CDP emulation command |
| `MobileEmulatorTest` | Emulates a mobile viewport |
| `SetGeoLocation` | Overrides browser geolocation |
| `BlockNetworkRequests` | Blocks CSS and image resources |
| `NetworkFailedRequest` | Fails matching intercepted requests |
| `NetworkMocking` | Rewrites matching request URLs |
| `NetworkLogActivity` | Logs request URLs and response statuses |
| `NetworkSpeed` | Applies latency and bandwidth limits |
| `ConsoleLogsCapture` | Captures browser console logs |

## Other projects

The workspace also contains Maven and Eclipse projects for Selenium framework
design, TestNG, Cucumber, database testing, Selenium Grid, registration flows,
and end-to-end purchases.
