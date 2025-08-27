package configurations;


import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	@Before("@setup")
    public void setUpForLogin() {
        // Initialize the driver specifically for scenarios that require login
        WebDriver driver = BaseTest.getDriver();
        driver.manage().window().maximize();
        System.out.println("Before hooks");
    }

    @After("@setup")
    public void tearDownForLogin() {
    	System.out.println("After hooks");
       // BaseTest.closeDriver();
        
    }

}
