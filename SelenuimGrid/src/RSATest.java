import org.openqa.selenium.By;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;
import java.net.URL; //-> Deprecated now use URI  //URL Universal resources locator , Uniform resource Identifier URI
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException; 
public class RSATest {

	@Test 
	public void HomePageCheck() throws MalformedURLException, URISyntaxException
	{
		DesiredCapabilities caps = new DesiredCapabilities();
		//caps.setBrowserName("MicrosoftEdge");
		// caps.setPlatform(Platform.WINDOWS); 
		caps.setCapability(CapabilityType.BROWSER_NAME,"MicrosoftEdge");
		WebDriver driver = new RemoteWebDriver(new URI("http://172.20.176.1:4444").toURL(), caps);
		driver.get("http://rahulshettyacademy.com");
		System.out.println(driver.getTitle());
		driver.close();
	}
}
