package WebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnClear {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.vtiger.com/vtigercrm/");
		
		// to clear the available data, storing the in the reference variable
		
		WebElement ele = driver.findElement(By.id("username"));
		ele.clear();
		ele.sendKeys("sheela");
		
		WebElement elem = driver.findElement(By.id("password"));
		elem.clear();
		elem.sendKeys("sheela123");
		
	}

}
