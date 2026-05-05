package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByContains {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		
		//by using xpathBycontains
		driver.findElement(By.xpath("//input[contains(@title,'Search for Products')]")).sendKeys("shoes");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='✕']")).click();
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		
		//navigate the demowebshop
		driver.navigate().to("https://demowebshop.tricentis.com/");
		
		
		driver.quit();
	}

}
