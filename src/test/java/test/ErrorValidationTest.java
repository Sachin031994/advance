package test;

import java.io.IOException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import testComponents.Retry;
import testComponents.TestBase;

public class ErrorValidationTest extends TestBase {

	@Test(groups= {""}, retryAnalyzer=Retry.class)
	public void errorvalidation() throws IOException, InterruptedException {

		

		pageObjectManager.getLoginPage().enterEmail("Testof@gmail.com");
		pageObjectManager.getLoginPage().enterPassword("Test@1234");
		pageObjectManager.getLoginPage().loginbutton();
		

	}

}
