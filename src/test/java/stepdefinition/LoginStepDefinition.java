package stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.en.*;

public class LoginStepDefinition {

    WebDriver driver;
@Given("user is on the login page")
public void user_is_on_the_login_page() {
	driver= new FirefoxDriver();
	driver.manage().window().maximize();
	driver.get("https://www.saucedemo.com");
   
}

@When("user enters valid username")
public void user_enters_valid_username() {
	driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("standard_user");
	
    
}

@When("user enters valid password")
public void user_enters_valid_password() {
	driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("secret_sauce");
}

@When("user clicks on login button")
public void user_clicks_on_login_button() {
	driver.findElement(By.id("login-button")).click();

    
}

@Then("user should be successfully logged in")
public void user_should_be_successfully_logged_in() {
	String actualTitle=driver.findElement(By.xpath("//span[text()='Products']")).getText();
System.out.println(actualTitle);
    
}



}
