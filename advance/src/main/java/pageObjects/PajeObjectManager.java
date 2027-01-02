package pageObjects;

import org.openqa.selenium.WebDriver;

public class PajeObjectManager {
	WebDriver driver;
	LoginPage loginPage;
	DashboardPage dashboardPage;
	CartPage cartPage;
	
	public PajeObjectManager(WebDriver driver)
	{
		this.driver=driver;
		
	}
	
	
	public LoginPage getLoginPage()
	{
		loginPage=new LoginPage(driver);
		
		return loginPage;
		
	}
	
	public DashboardPage getDashboardPage()
	{
		dashboardPage=new DashboardPage(driver);
		
		return dashboardPage;
		
	}
	public CartPage getCartPage()
	{
		cartPage=new CartPage(driver);
		
		return cartPage;
		
	}

}
