package test;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import testComponents.TestBase;

public class StandAloneTest extends TestBase {

	@Test
	public void standAloneTest() throws IOException, InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		String product = "ZARA COAT 3";
		driver.findElement(By.id("userEmail")).sendKeys("Testofg123@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Test@1234");
		driver.findElement(By.id("login")).click();
		Thread.sleep(2000);
		List<WebElement> productNames = driver.findElements(By.cssSelector("h5 "));

		WebElement productele = productNames.stream().filter(s -> s.getText().equalsIgnoreCase(product)).findFirst()
				.orElse(null);
		productele.findElement(By.xpath("//div[@class='card-body']/button[2]")).click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[class*='flyInOut']")));
		System.out.println(driver.findElement(By.cssSelector("div[class*='flyInOut']")).getText());

		driver.findElement(By.cssSelector("button[routerlink='/dashboard/cart']")).click();

		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".infoWrap"));

		WebElement cartEle = cartProducts.stream()
				.filter(s -> s.findElement(By.cssSelector("h3")).getText().equalsIgnoreCase(product)).findFirst()
				.orElse(null);
		cartEle.findElement(By.cssSelector("button:first-child")).click();

		driver.findElement(By.cssSelector("input[placeholder='Select Country']")).sendKeys("Ind");

		List<WebElement> countries = driver.findElements(By.cssSelector(".ta-results button"));

		for (WebElement country : countries) {

			if (country.getText().equalsIgnoreCase("India")) {
				country.click();
				break;
			}

		}
		driver.findElement(By.xpath("//a[contains(text(),'Place Order')]")).click();

		 driver.findElement(By.xpath("//button[contains(text(),'Sign Out')]")).click();
	}

}
