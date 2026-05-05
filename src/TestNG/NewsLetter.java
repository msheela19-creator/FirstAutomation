package TestNG;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class NewsLetter extends BaseClass1{
	@Test
	public void newsletter() {
		driver.findElement(By.id("newsletter-email")).sendKeys("abcd");
		driver.findElement(By.id("newsletter-subscribe-button")).click();
		Reporter.log("subscribed",true);
	}

}
