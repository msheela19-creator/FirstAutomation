package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathUsingIndependentAndDependentWebelement {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		//xpath using independent and dependent webelement
		Thread.sleep(2000);
		driver.findElement(By.xpath("//label[text(),'Good']/..//type[contains(@name,'pollanswers')]")).click();
		
		
		
	
	}


}
