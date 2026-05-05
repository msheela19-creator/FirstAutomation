package TestNG;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Computers extends BaseClass1 {
@Test
public void clickonComputers() {
	driver.findElement(By.linkText("Computers")).click();
	Reporter.log("Computer page is displayed",true);
	
	
}
}
