package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnLinkText {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		//to click on log in link
		driver.findElement(By.linkText("Log in")).click();
		
		// to send email id in email id text box
		driver.findElement(By.name("Email")).sendKeys("msheela@gmail.com");
		driver.findElement(By.name("Password")).sendKeys("sheela");
	}

}
