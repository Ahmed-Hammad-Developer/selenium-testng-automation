# Selenium 4 Latest Feature Examples

This Eclipse/Maven project demonstrates Selenium 4 features that use Chrome
DevTools Protocol (CDP), the Selenium DevTools API, browser logging, and
Chrome-specific emulation. The examples are standalone Java classes with
`main` methods, so each class can be run independently for learning or
debugging.

> The project folder name is intentionally preserved as `SelenuimFeatureLatest`
> because it is the existing Eclipse project name.

## 1. Prerequisites

### Required software

1. Install a 64-bit Java JDK that supports Java 25.
2. Install Eclipse with the Maven integration and Java Development Tools.
3. Install Google Chrome.
4. Download a ChromeDriver build that exactly matches the installed Chrome
   major version.
5. Use Windows or update the driver path in every example for macOS/Linux.

### Project dependencies

The `pom.xml` configures:

```xml
<dependency>
  <groupId>org.seleniumhq.selenium</groupId>
  <artifactId>selenium-java</artifactId>
  <version>4.53.0</version>
</dependency>
```

This provides Selenium WebDriver, ChromeDriver, DevTools, and the CDP model
classes. The project also includes TestNG 7.12.0 even though the current
classes use direct `main` methods.

The Maven compiler is configured for Java release 25:

```xml
<sourceDirectory>src</sourceDirectory>
<release>25</release>
```

## 2. Import and configure the project

1. Open Eclipse.
2. Select **File > Import > Existing Maven Projects**.
3. Select the `SelenuimFeatureLatest` folder.
4. Wait for Maven to download dependencies.
5. Update `webdriver.chrome.driver` in the example you want to run.

The local Windows path used in the examples is:

```text
C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe
```

For your computer, change it to the actual location of `chromedriver.exe`.
Alternatively, remove `System.setProperty(...)` and let Selenium Manager select
and manage a compatible driver.

```java
ChromeDriver driver = new ChromeDriver();
```

## 3. Maven commands

Run these commands from `SelenuimFeatureLatest`:

```powershell
mvn clean
mvn compile
```

The compiled classes appear in `target/classes`. Eclipse and Maven build
output is ignored by Git.

If Maven reports that CDP classes such as `v157` do not exist, align the
`org.openqa.selenium.devtools.vXXX` imports with the CDP packages in the
installed Selenium 4.53.0 JAR.

## 4. What Chrome DevTools and CDP do

Chrome exposes browser internals through the Chrome DevTools Protocol. CDP can
control network traffic, emulation, browser events, authentication, and other
Chromium behavior that standard WebDriver DOM commands cannot control directly.

Selenium provides two common ways to send CDP commands:

1. **Typed Selenium API**  
   Example: `devTools.send(Network.enable(...))`
2. **Raw CDP command**  
   Example: `driver.executeCdpCommand("Network.emulateNetworkConditions", map)`

Typed APIs are easier to read and provide Java objects. Raw CDP commands are
useful when the required command is not wrapped by the installed Selenium
version.

Typical setup:

```java
ChromeDriver driver = new ChromeDriver();
DevTools devTools = driver.getDevTools();
devTools.createSession();
```

This creates a CDP session attached to the Chrome instance. Every example that
uses CDP should normally clean up with `driver.quit()`.

## 5. Example guide

### `BasicAuthentication.java`

Purpose:

- Demonstrates Selenium 4 HTTP Basic Authentication.
- Avoids entering credentials through an unsupported browser alert.
- Shows how to limit credentials to matching hosts.

Step by step:

1. Create a ChromeDriver instance.
2. Create a `Predicate<URI>` that accepts only URLs from `httpbin.org`.
3. Register `foo` and `bar` with `HasAuthentication.register(...)`.
4. Open `https://httpbin.org/basic-auth/foo/bar`.
5. Selenium handles the HTTP 401 authentication challenge.
6. Wait for the response body and print it.
7. Quit the browser.

Use environment variables or a secrets manager instead of hard-coded passwords
in a real automation suite.

### `CdpCommandsTest.java`

Purpose:

- Explains Selenium-to-CDP command flow.
- Demonstrates the raw `executeCdpCommand(...)` API.
- Overrides the viewport width and height for a mobile layout.

Step by step:

1. Start Chrome with ChromeDriver.
2. Create a DevTools session.
3. Build a `Map<String, Object>` containing CDP emulation parameters.
4. Call
   `Emulation.setDeviceMetricsOverride`.
5. Open the Angular demo application.
6. Expand the responsive navigation menu.
7. Wait for the menu animation.
8. Click **Library**.

This example is useful when a new CDP command has not been wrapped in a typed
Selenium method.

### `MobileEmulatorTest.java`

Purpose:

- Emulates a mobile viewport with Chrome CDP.
- Tests responsive navigation and device-sized layout behavior.

Step by step:

1. Start Chrome.
2. Open a DevTools session.
3. Send `Emulation.setDeviceMetricsOverride`.
4. Set width to 600 pixels, height to 1000 pixels, and enable mobile mode.
5. Open the Angular demo.
6. Click `.navbar-toggler`.
7. Wait for the menu animation.
8. Click **Library**.

The `deviceScaleFactor` in this example is currently set to 50. For realistic
device testing, use a normal pixel ratio such as 1, 2, or 3.

### `SetGeoLocation.java`

Purpose:

- Overrides the browser Geolocation API.
- Verifies that a page receives mocked latitude and longitude.

Step by step:

1. Start Chrome.
2. Open a DevTools session.
3. Create a map containing:
   - Madrid latitude: `40.4168`
   - Madrid longitude: `-3.7038`
   - Accuracy: `1` meter
4. Call `Emulation.setGeolocationOverride`.
5. Open `https://the-internet.herokuapp.com/geolocation`.
6. Click **Where am I?**.
7. Read `lat-value` and `long-value`.
8. Print the mocked coordinates.

CDP geolocation affects `navigator.geolocation`. It does not change the
browser's public IP address. Server-side location detection, regional catalogs,
currency, and IP blocking may require a proxy or an application-level test
double.

### `BlockNetworkRequests.java`

Purpose:

- Blocks CSS and image downloads.
- Measures whether the functional flow becomes faster.

Step by step:

1. Start Chrome.
2. Enable the CDP Network domain.
3. Configure blocked URL patterns:
   - `*.jpg`
   - `*.jpeg`
   - `*.png`
   - `*.webp`
   - `*.css`
4. Record the start time.
5. Open the Angular demo.
6. Browse products and add Selenium.
7. Print the confirmation text and elapsed time.
8. Quit Chrome.

Do not use this mode for visual, layout, or styling validation because blocked
stylesheets and images can change the result.

### `NetworkFailedRequest.java`

Purpose:

- Intercepts and fails matching API requests.
- Tests frontend error handling for a failed `GetBook` request.

Step by step:

1. Start Chrome.
2. Enable CDP Fetch interception.
3. Create a request pattern matching `*GetBook*`.
4. Listen for `Fetch.requestPaused`.
5. Print the intercepted URL.
6. Fail the request with `ErrorReason.FAILED`.
7. Open the Angular demo.
8. Click the library button.
9. Print the visible page text.
10. Quit Chrome.

This validates a frontend fallback or error state without stopping the whole
browser or changing application backend code.

### `NetworkMocking.java`

Purpose:

- Intercepts an HTTP request and rewrites its URL.
- Changes `AuthorName=shetty` to `AuthorName=BadGuy`.

Step by step:

1. Start Chrome.
2. Enable the CDP Fetch domain.
3. Listen for paused requests.
4. Read the original URL.
5. If the URL contains `shetty`, replace the author query value.
6. Call `Fetch.continueRequest` with the mocked URL.
7. Allow unrelated requests to continue unchanged.
8. Open the application and click the library button.
9. Wait briefly and inspect the rendered content.
10. Quit Chrome.

Every paused request must be continued, fulfilled, or failed. Leaving a
request paused can make the page hang.

### `NetworkLogActivity.java`

Purpose:

- Logs browser HTTP request URLs.
- Logs response URLs and status codes.
- Flags status codes beginning with `4`.

Step by step:

1. Start Chrome.
2. Enable the CDP Network domain.
3. Listen for `Network.requestWillBeSent`.
4. Listen for `Network.responseReceived`.
5. Open the Angular demo.
6. Click the library button.
7. Inspect console output.

For a stable suite, add explicit waits before closing and use `driver.quit()`
as the final cleanup step.

### `NetworkSpeed.java`

Purpose:

- Applies network latency and bandwidth limits.
- Detects failed or timed-out loads.
- Measures navigation and interaction duration.

Step by step:

1. Start Chrome.
2. Enable CDP Network monitoring.
3. Call `Network.emulateNetworkConditions` with:
   - `offline`: `false`
   - `latency`: `3000` ms
   - `downloadThroughput`: `20000` bytes/second
   - `uploadThroughput`: `100000` bytes/second
   - `connectionType`: `ethernet`
4. Listen for `Network.loadingFailed`.
5. Record the start time.
6. Open the Angular demo.
7. Wait for the library button and click it.
8. Wait for the URL and library content.
9. Print elapsed time and library text length.
10. Quit Chrome.

Set `offline` to `true` to test an unavailable network, or set throughput to
`-1` to disable throttling.

### `ConsoleLogsCapture.java`

Purpose:

- Captures browser console logs.
- Displays log level, timestamp, and message.

Step by step:

1. Start Chrome.
2. Open the Angular demo.
3. Complete a browse, cart, and quantity flow.
4. Read `LogType.BROWSER`.
5. Loop through `LogEntries`.
6. Print each entry.
7. Quit Chrome.

Browser log support varies between Chrome versions and driver configurations.
Capture logs at failure checkpoints rather than relying on one final capture
after the browser has been closed or navigated away.

## 6. Running an example

1. Open Eclipse.
2. Expand `src/NewFeature`.
3. Open an example Java file.
4. Confirm the ChromeDriver path is valid.
5. Right-click the file.
6. Select **Run As > Java Application**.

The console will show the result of the example. Browser network and CDP
exceptions may also appear in the Eclipse console.

## 7. Chrome and ChromeDriver versioning

ChromeDriver must match Chrome. If Chrome updates, the driver may stop working
and Selenium CDP package imports may need to change.

Check versions:

```powershell
chrome.exe --version
chromedriver.exe --version
```

In Eclipse, if `v157` imports do not exist or types have changed:

1. Confirm the Selenium JAR under Maven Dependencies.
2. Inspect the available `org.openqa.selenium.devtools.vXXX` packages.
3. Update all CDP imports in the affected class.
4. Check method signatures using Eclipse autocomplete.

## 8. Recommended test practices

- Use explicit waits instead of `Thread.sleep`.
- Use `try/finally` or TestNG/JUnit cleanup hooks to call `driver.quit()`.
- Store credentials and private URLs outside source code.
- Run visual tests without blocked CSS or images.
- Add assertions after mocking or throttling.
- Keep network listeners active until their expected requests finish.
- Use Selenium Manager or a driver manager for CI where possible.
- Run CDP examples in a real Chrome session; tests should not depend on a
  manually hard-coded driver path in CI.

## 9. Git ignore rules

The project ignores `bin/` in its local `.gitignore`, while the repository's
root `.gitignore` excludes Maven target output and IDE metadata. Do not commit:

- `.settings/`
- `.classpath`
- `.project`
- `bin/`
- `target/`
- `test-output/`
- `.class` files
