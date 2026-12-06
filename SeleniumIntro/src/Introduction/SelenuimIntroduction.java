package Introduction;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class SelenuimIntroduction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Invoking Browser

		// Chrome - ChromeDriver exten->Methods close get

		// Firefox- FirefoxDriver ->methods close get

		// WebDriver  close  get

		// WebDriver methods + class methods


		//###### ChromeDriver.exe -> middelman proxy -> Chrome Browser 
		
		// WebDriver driver = new ChromeDriver();  // handled by selenuim manager  in background to check if there are steps 
		
		//###### to invoke the driver or not and if not it will connect to web and  download the appropriate Chrome Driver for you 
		//###### and place it in the right path , not this will take some time 
		
		
		//############ second way we can invoke it manually by install the compatible Browser driver

//        ChromeOptions options = new ChromeOptions();
//
//        options.addArguments("--remote-allow-origins=*");
//
		  //System.setProperty("webdriver.chrome.driver", "C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");  // key and value 
          //##### webdriver.chrome.driver -> path value
		  // WebDriver driver = new ChromeDriver();  // pass the options here




		//Firefox

//		System.setProperty("webdriver.gecko.driver", "C:/Users/ahmed/Documents/My_Tools/geckodriver-v0.37.1-win64/geckodriver.exe");
//		WebDriver driver = new FirefoxDriver();
//
//
//
//		//Microsoft Edge
//
		System.setProperty("webdriver.edge.driver", "C:/Users/ahmed/Documents/My_Tools/edgedriver_win64/msedgedriver.exe");

		WebDriver driver = new EdgeDriver();






		driver.get("https://rahulshettyacademy.com");

		System.out.println(driver.getTitle());

		System.out.println(driver.getCurrentUrl());

		driver.close();

		//driver.quit();

	}

}
