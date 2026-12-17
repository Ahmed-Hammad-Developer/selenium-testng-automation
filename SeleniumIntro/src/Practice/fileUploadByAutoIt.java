/*
 * ============================================================================
 * STEP-BY-STEP GUIDE: AUTOMATING WINDOWS FILE UPLOAD WITH AUTOIT & SELENIUM
 * ============================================================================
 *
 * PART 1: WHAT THE AUTOIT SCRIPT DOES ON THE WINDOWS DIALOG
 * ----------------------------------------------------------------------------
 * // Shift focus to the file upload windows
 *   - Once the browser triggers the native Windows file-chooser dialog (for
 *     example, a dialog titled "Open"), Selenium WebDriver cannot interact with
 *     it because it lives outside the browser's web page (DOM).
 *   - AutoIt waits for that OS window to become active/present and sets focus
 *     on the window and/or target input control so keystrokes or control actions
 *     reach the right dialog instead of another open application.
 *
 * // set text/path into file name edit box
 *   - AutoIt locates the "File name" text field inside the upload window (such
 *     as control "Edit1") and places the full path of the file to upload into
 *     it (for example, "C:\path\to\file.pdf").
 *   - Setting the full path directly avoids manual typing mistakes and works
 *     even if the file is in a different folder than the one currently open.
 *
 * // click open to upload file
 *   - AutoIt triggers the "Open" button control on the dialog (such as
 *     "Button1"), which confirms the file selection, closes the Windows
 *     dialog, and hands the selected file back to the web page's file input.
 *
 *
 * PART 2: CREATING, SAVING, AND COMPILING THE AUTOIT SCRIPT
 * ----------------------------------------------------------------------------
 * Au3info - record window component objects
 *   - Open "AutoIt v3 Window Info" (Au3Info) while the Windows file upload
 *     dialog is visible on screen.
 *   - Drag the Finder Tool onto the dialog window itself and onto each control
 *     you want to automate (such as the File name text box and the Open button).
 *   - Read and note the exact Window Title (e.g., "Open") and each control's
 *     Class and Instance (e.g., Class: Edit, Instance: 1 -> "Edit1";
 *     Class: Button, Instance: 1 -> "Button1").
 *
 * Build Script - scite.exe
 *   - Open the AutoIt script editor (SciTE / SciTE-Lite) and write the AutoIt
 *     commands (such as WinWaitActive, ControlFocus, ControlSetText, and
 *     ControlClick) using the window title and control identifiers recorded in
 *     Au3Info.
 *   - You can also run/test the script directly from the editor before
 *     compiling it to verify that it focuses the window, fills the path, and
 *     clicks Open as expected.
 *
 * Save it - .au3 extension
 *   - Save the script file with the ".au3" extension (for example,
 *     fileUploadScriptAutoIt.au3).
 *   - Keep it in a clean project or workspace folder so it is easy to find,
 *     maintain, and recompile later if your file path or dialog details change.
 *
 * Convert file into .exe by compiling .au3 file
 *   - Compile the saved ".au3" script into a standalone Windows executable
 *     (".exe", such as fileUploadScriptAutoIt.exe) using the AutoIt compiler
 *     (for example, from SciTE or via right-click -> Compile Script).
 *   - Compiling packages the script so it can be launched directly from Java
 *     without requiring the user or test runner to manually invoke the script
 *     interpreter on the ".au3" source file.
 *
 *
 * PART 3: INTEGRATING WITH SELENIUM IN JAVA
 * ----------------------------------------------------------------------------
 * Call .exe file with Runtime class in java into your selenium tests
 *   - In your Selenium Java test, first click the web element that opens the
 *     native Windows file upload dialog, and give the OS a short moment for
 *     the dialog window to appear.
 *   - Then use Java's Runtime class (Runtime.getRuntime().exec(...)) to launch
 *     the compiled ".exe" file path so AutoIt completes the Windows dialog
 *     steps while Selenium continues the rest of the browser test flow.
 * ============================================================================
 */


package Practice;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class fileUploadByAutoIt {

	public static void main(String[] args) throws IOException, InterruptedException {

		/*
		 * Explanation: Integrating Selenium WebDriver with AutoIt for File Uploads
		 *
		 * 1. Why AutoIt is invoked after clicking:
		 *    Clicking "Upload an Image" opens a native Windows file-chooser dialog
		 *    ("Open"). Selenium cannot control OS-level dialogs directly, so we
		 *    launch the compiled AutoIt script (.exe) right after the click.
		 *
		 * 2. Why an explicit wait is used on the button:
		 *    Material UI (MuiButton...) buttons on web apps may still be rendering
		 *    or settling when the page loads, so waiting for elementToBeClickable
		 *    avoids flaky clicks.
		 *
		 * 3. How the .exe path is launched:
		 *    ProcessBuilder handles spaces in Windows paths cleanly when passed as
		 *    separate arguments, and .start() triggers the compiled AutoIt script.
		 */

		// Optional: set ChromeDriver path if not managed by Selenium Manager / PATH
		// System.setProperty("webdriver.chrome.driver", "C:\\work\\chromedriver.exe");

		// Get the current project folder path as the download directory
		String downloadPath = System.getProperty("user.dir");

		// Optional: uncomment if you need to specify chromedriver.exe manually
		// System.setProperty("webdriver.chrome.driver", "C:\\work\\chromedriver.exe");

		// Configure Chrome preferences: disable popup blocking and set download folder
		HashMap<String, Object> chromePrefs = new HashMap<String, Object>();
		chromePrefs.put("profile.default_content_settings.popups", 0);
		chromePrefs.put("download.default_directory", downloadPath);

		// Attach preferences to ChromeOptions and pass them to ChromeDriver
		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", chromePrefs);

		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		// Target file saved inside the project folder (user.dir)
		File downloadedFile = new File(
			downloadPath + "\\Ahmed_Khaled_Hammad_Quality_Engineer_page-0001.jpg"
		);

		try {

			// Open the ilovepdf PDF-to-JPG converter page
			driver.get("https://www.ilovepdf.com/ar/pdf_to_jpg");

			// Wait until the "حدد ملفات PDF" button (#pickfiles) is clickable
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			WebElement uploadButton = wait.until(
				ExpectedConditions.elementToBeClickable(By.id("pickfiles"))
			);

			// Click the button to open the native Windows "Open" file dialog
			uploadButton.click();

			// Give the Windows file dialog a brief moment to appear before running AutoIt
			Thread.sleep(1000);

			// Run the compiled AutoIt script to enter the file path and click Open
			String autoItExePath =
				"C:\\Users\\ahmed\\Documents\\00-EmbeddedSystem\\15-Testing\\AutomationTestingByRahul\\01_EclipseWorkSpace\\fileUploadScriptAutoIt.exe";

			/*
			 * Execute the compiled AutoIt script via Runtime.getRuntime().exec(...)
			Process process = Runtime.getRuntime().exec(new String[] { autoItExePath });
			process.waitFor();
			 * */
			ProcessBuilder processBuilder = new ProcessBuilder(autoItExePath);
			processBuilder.start();
			
			// --- STEP 2: Click "تحويل إلى JPG" (processTask) ---
			/*
			 * // Click convert / process task button
			 * Waits until #processTask is clickable after the file is uploaded,
			 * then clicks it to convert the PDF into JPG / downloadable output.
			 */
			WebElement convertButton = wait.until(
				ExpectedConditions.elementToBeClickable(By.id("processTask"))
			);
			convertButton.click();

			// --- STEP 3: Code to download the file - Selenium script ---
			/*
			 * // code to download the file - selenium script
			 * Depending on the site flow, conversion may auto-trigger a download
			 * or reveal a download action button/link. Wait briefly for the
			 * download/action control to appear; if a separate download button is
			 * shown, click it here.
			 */


			// Example: if a download button/link appears after conversion, click it:
			// By downloadLocator = By.cssSelector("a.downloader__btn, button[id*='download']");
			// WebElement downloadBtn = new WebDriverWait(driver, Duration.ofSeconds(20))
			//         .until(ExpectedConditions.elementToBeClickable(downloadLocator));
			// downloadBtn.click();

			// --- STEP 4: Verify if the exact file is successfully downloaded ---
			/*
			 * // verify if the file is successfully downloaded.
			 * // Java file package.
			 */
			Thread.sleep(15000);
			if (downloadedFile.exists() && downloadedFile.length() > 0) {
				System.out.println("File downloaded: " + downloadedFile.getAbsolutePath());

				// 4. Delete the file from the system after verification
				if (downloadedFile.delete()) {
					System.out.println("File deleted successfully.");
				}
			} else {
				System.out.println("File not found.");
			}

		} finally {
			driver.quit();
		}
	}
}