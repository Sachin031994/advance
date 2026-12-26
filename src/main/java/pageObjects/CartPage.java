package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponents.AbstartComponents;

public class CartPage extends AbstartComponents {
	WebDriver driver;
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	//List<WebElement> cartProducts = driver.findElements(By.cssSelector(".infoWrap"));
	
	@FindBy(css=".infoWrap")
	List<WebElement> cartProducts;
	By buyButton=By.cssSelector("button:first-child");
	//	driver.findElement(By.cssSelector("input[placeholder='Select Country']"))
	@FindBy(css="input[placeholder='Select Country']")
	WebElement enterCountryDetails;
	//driver.findElements(By.cssSelector(".ta-results button"));
	@FindBy(css=".ta-results button")
	List<WebElement> countriesList;
	//driver.findElement(By.xpath("//a[contains(text(),'Place Order')]"))
	@FindBy(xpath="//a[contains(text(),'Place Order')]")
	WebElement placeOrderbutton;
	
	
	public void selectProductToBuy(String product)
	{
		//sample test to push to git hub
		WebElement cartEle = cartProducts.stream()
				.filter(s -> s.findElement(By.cssSelector("h3")).getText().equalsIgnoreCase(product)).findFirst()
				.orElse(null);
		cartEle.findElement(buyButton).click();
	}
	
	public void enterCountry(String countryName)
	{
		
		enterCountryDetails.sendKeys(countryName);
	}
	
	public void selectCountry()
	{
		for (WebElement country : countriesList) {

			if (country.getText().equalsIgnoreCase("India")) {
				country.click();
				break;
			}

		}
	}
	
	public void placeOrder()
	{
		placeOrderbutton.click();
	}
	
	
}
