package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnId {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		//to find locator using id and send keys in the text field books
		driver.findElement(By.id("small-searchterms")).sendKeys("books");
		//to find locator using id and click on subscribe button
		driver.findElement(By.id("newsletter-subscribe-button")).click();
		
	}

}
