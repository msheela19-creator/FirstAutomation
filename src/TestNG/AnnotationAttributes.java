package TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class AnnotationAttributes {
@Test(enabled = false,priority = -8)
public void demo()
{
	WebDriver driver = new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/");
	Reporter.log("Welcomepage is Displayed",true);
	
}

@Test(dependsOnMethods = "register",priority = -2)
public void login() {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/login");
	Reporter.log("Loginpage is dispalyed",true);
}

@Test
public void register() {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/register");
	Reporter.log("Registerpage is displayed",true);
}
}
