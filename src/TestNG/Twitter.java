package TestNG;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Twitter extends BaseClass1 {
	@Test
	public void clickonTwitter() {
		driver.findElement(By.linkText("Twitter")).click();
		Reporter.log("Twitter page is displayed",true);
	}

}
