package TestNG;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class DigitaalDownloads extends BaseClass1{
	@Test
	public void digita() {
		driver.findElement(By.linkText("Digital downloads")).click();
		Reporter.log("Digital downlaods page is displayed",true);
	}

}
