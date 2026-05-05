package RedBusAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartPrintingAllTheIphoneNamesandPrices {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.flipkart.com/");
	
	driver.findElement(By.xpath("//input[@type='text']")).sendKeys("iphone 17");
	driver.findElement(By.xpath("//span[text()='✕']")).click();
	
}
}
