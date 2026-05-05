package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Electronics extends BaseClass1 {
	@Test
	public void clickonElectronics() {
		driver.findElement(By.partialLinkText("Electronics")).click();
		Reporter.log("Electronics page is dispalyed",true);
	}
	
	@Test
	public void clickonAppearals() {
		driver.findElement(By.linkText("Apparel & Shoes")).click();
		Reporter.log("Appearals page is displayed",true);
	}
}
