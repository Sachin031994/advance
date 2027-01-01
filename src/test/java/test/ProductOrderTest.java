package test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import testComponents.TestBase;

public class ProductOrderTest extends TestBase {

	@Test(dataProvider="getData")
	public void Placeorder(HashMap<String,String> input) throws IOException, InterruptedException {

		

		pageObjectManager.getLoginPage().enterEmail(input.get("email"));
		pageObjectManager.getLoginPage().enterPassword(input.get("password"));
		pageObjectManager.getLoginPage().loginbutton();
		Thread.sleep(2000);
		pageObjectManager.getDashboardPage().selectProduct(input.get("product"));
		Assert.assertEquals(pageObjectManager.getDashboardPage().getPopupMessage(), "Product Added To Cart");
		pageObjectManager.getCartPage().goToCartPage();
		Thread.sleep(2000);
		pageObjectManager.getCartPage().selectProductToBuy(input.get("product"));
		pageObjectManager.getCartPage().enterCountry("India");
		pageObjectManager.getCartPage().selectCountry();
		pageObjectManager.getCartPage().placeOrder();
		pageObjectManager.getCartPage().logout();
		pageObjectManager.getCartPage().logout();

	}
	
	@DataProvider	
	public Object[][] getData() throws IOException
	{
			//return new Object[][] {{"Testofg123@gmail.com","Test@1234","ADIDAS ORIGINAL"},{"Testofg456@gmail.com","Test@1234","ZARA COAT 3"}};
			
			/*Hashmap to send data
			HashMap<Object,Object> map=new HashMap<Object,Object>();
			map.put("email", "Testofg123@gmail.com");
			map.put("password", "Test@1234");
			map.put("product", "ADIDAS ORIGINAL");
			
			HashMap<Object,Object> map1=new HashMap<Object,Object>();
			map1.put("email", "Testofg456@gmail.com");
			map1.put("password", "Test@1234");
			map1.put("product", "ZARA COAT 3");
			
			return new Object[][] {{map},{map1}};*/
		
		
		List<HashMap<String, String>> data=	getDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\data\\PurchaseOrder.json");
		
		return new Object[][] {{data.get(0)},{data.get(1)}};
			}
	
	
	
	
	
	

}
