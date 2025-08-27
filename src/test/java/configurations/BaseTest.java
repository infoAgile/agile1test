package configurations;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {
	
	 public static WebDriver driver;

	    public static WebDriver getDriver() {
	        if (driver == null) {
	            // For example, initializing ChromeDriver
	            driver = new ChromeDriver();
	        }
	        return driver;
	    }

	    public static void closeDriver() {
	        if (driver != null) {
	            driver.quit();
	            driver = null;
	        }
	    }

}
