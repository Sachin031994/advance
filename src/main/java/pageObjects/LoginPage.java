package pageObjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponents.AbstartComponents;

public class LoginPage extends AbstartComponents {

	WebDriver driver;
	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="userEmail")
	WebElement UserId;
	@FindBy(id="userPassword")
	WebElement Password;
	@FindBy(id="login")
	WebElement Loginbutton;
	
	//List<WebElement> productNames = driver.findElements(By.cssSelector("h5 "));
	//driver.findElement(By.id("userEmail")).sendKeys("Testofg123@gmail.com");
//	driver.findElement(By.id("userPassword")).sendKeys("Test@1234");
	//driver.findElement(By.id("login")).click();

	
	
	
	public void enterEmail(String email)
	{
		UserId.sendKeys(email);
		
	}
	public void enterPassword(String password)
	{
		Password.sendKeys(password);
	}
	
	public void loginbutton()
	{
		Loginbutton.click();
	}
	
	

}
