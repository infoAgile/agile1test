package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import configurations.BaseTest;
import io.cucumber.java.en.*;

public class LoginSteps {
	
	WebDriver driver;

	@Given("I am on the login page")
	public void i_am_on_the_login_page() {
	    BaseTest.driver.navigate().to("https://saucedemo.com/v1");
	}


	public void i_enter_username_and_password(String string, String string2) {
		WebElement usernameField = driver.findElement(By.id("user-name"));
		usernameField.sendKeys(string);
		
		WebElement passwordField = driver.findElement(By.id("password"));
		passwordField.sendKeys(string2);
		
		WebElement loginBUtton = driver.findElement(By.id("login-button"));
		loginBUtton.click();
	}

	@Then("I should be redirected to the product page")
	public void i_should_be_redirected_to_the_product_page() {
		WebElement productTitle = driver.findElement(By.xpath("//div[text() = 'Products']"));
		if (productTitle.isDisplayed()) {
			System.out.println("passed");
		} else {
			System.out.println("Failed");
		}
		

	}

	@Then("I should see the message {string}")
	public void i_should_see_the_message(String string) {

	}
	
	
	
	
	
	
	
	
	
	// checkout steps
	
	@Given("I am logged in successfully")
	public void i_am_logged_in_successfully() {
	    
	}

	@Given("I am on the checkout page")
	public void i_am_on_the_checkout_page() {
	    
	}

	@When("I add checkout information")
	public void i_add_checkout_information() {
	   
	}

	@When("I click on the checkout button")
	public void i_click_on_the_checkout_button() {
	 
	}

	@Then("my purchase should be completed")
	public void my_purchase_should_be_completed() {
	 
	}


	
	
	
	
	

}
