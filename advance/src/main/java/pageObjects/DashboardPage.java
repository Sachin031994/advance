package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponents.AbstartComponents;

public class DashboardPage extends AbstartComponents{
	WebDriver driver;

	public DashboardPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[@class='card-body']")
	List<WebElement> products;
	By AddtoCartButton=By.cssSelector(".card-body button:last-of-type");
	By CartPopUpmessage=By.cssSelector("div[class*='flyInOut']");
	
	
	
	
	
	
	public void selectProduct(String product) throws InterruptedException
	{
		/*for(WebElement productele: products)
		{
			if(productele.findElement(By.cssSelector("h5 b")).getText().equalsIgnoreCase(product))
			{
				productele.findElement(By.xpath("//following-sibling::button[2]")).click();
			}*/
		
		WebElement productele = products.stream().filter(s -> s.findElement(By.cssSelector("h5 b")).getText().equalsIgnoreCase(product)).findFirst()
				.orElse(null);
		System.out.println(productele.findElement(By.cssSelector("h5 b")).getText());
		productele.findElement(AddtoCartButton).click();
	}

	public String getPopupMessage()
	{
		waituntillocator(CartPopUpmessage);
		return driver.findElement(CartPopUpmessage).getText();
		

	}



	
}
