package abstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstartComponents {
	WebDriver driver;
	
	
	public AbstartComponents(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css="button[routerlink='/dashboard/cart")
	WebElement addToCart;
	//driver.findElement(By.cssSelector("button[routerlink='/dashboard/cart']")).click();
	//driver.findElement(By.cssSelector("li:nth-child(5)"))
	@FindBy(css="li:nth-child(5) button:nth-child(1)")
	WebElement signOutButton;
	
	
	public void goToCartPage() 
	{
		addToCart.click();
		
	}
	public void logout() throws InterruptedException
	
	{
		Thread.sleep(2000);
		signOutButton.click();
		
	}

	public void waituntilvisibilityOfelemt(WebElement element)
	{
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void waituntillocator(By loc)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(loc));
	}

}
