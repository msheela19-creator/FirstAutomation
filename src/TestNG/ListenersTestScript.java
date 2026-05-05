package TestNG;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ListenerImplementation.class)
public class ListenersTestScript extends Baseclass {
	@Test
	public void login() {
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("purnitaqspiders2609@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("qspider@123");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		Assert.assertEquals(driver.getTitle(), "Demo","Home page is not displayed");
		Reporter.log("Home page is dispalyed",true);
		
	}

}
