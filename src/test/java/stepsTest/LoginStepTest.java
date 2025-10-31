package stepsTest;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class LoginStepTest {
	
	WebDriver driver;
	@Given("the user is on fb create user page")
	public void the_user_is_on_fb_create_user_page() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("the_user_is_on_fb_create_user_page");
		
		System.setProperty("webdriver.chrome.driver", "D:\\learning\\WORKSPACE\\BDDBASE\\resources\\exes\\chromedriver.exe");
		driver=new ChromeDriver();
//		driver.get("https://www.abcduae.com/"); 
		driver.get("https://serviceonline.gov.in/preprod/");
//		driver.findElement(By.linkText("Create New Account")).click();
	      
	}

	@When("he enters user first name")
	public void he_enters_user_first_name() {
	    // Write code here that turns the phrase above into concrete actions
	      System.out.println("he enters user first name");
	      	      
	      JavascriptExecutor js=(JavascriptExecutor)driver;
	      js.executeScript("$('#navbarResponsive > ul > li:nth-child(4) > a').click()");     
	      
	      
		  driver.switchTo().frame(driver.findElement(By.id("iframeIdLogin")));
		  driver.findElement(By.id("userName")).sendKeys("brkex@yahoo.co.in");
		  
	}

	@Then("check username is present in textbox")
	public void check_username_is_present_in_textbox() {
	    // Write code here that turns the phrase above into concrete actions
	 //     System.out.println("check_username_is_present_in_textbox");
	 //     String actual= driver.findElement(By.id("email")).getAttribute("value");
	 //     Assert.assertEquals("tt4bt", actual);
		driver.findElement(By.id("password")).sendKeys("Admin@123");
		driver.findElement(By.id("captchaAnswer")).sendKeys("jw62ka");
		driver.findElement(By.cssSelector(".btn.btn-success")).click();
	}
}
