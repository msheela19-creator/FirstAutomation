package RedBusAssignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CitBank {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get("https://www.cit.com/cit-bank/resources/calculators/certificate-of-deposit-calculator");
	
	JavascriptExecutor js = (JavascriptExecutor) driver;
	WebElement ele = driver.findElement(By.xpath("//button[@type='submit']"));
	js.executeScript("arguments[0].scrollIntoView(false)",ele);
	
	
	WebElement deposit = driver.findElement(By.xpath("//input[contains(@id,'mat-input')]"));
	deposit.clear();
	deposit.sendKeys("200000");
	
	WebElement length = driver.findElement(By.xpath("(//input[contains(@id,'mat-input')])[2]"));
	length.clear();
	length.sendKeys("20");
	
   WebElement per = driver.findElement(By.xpath("(//input[contains(@id,'mat-input')])[3]"));
   per.clear();
   per.sendKeys("60");
	
	//driver.quit();
}
}
