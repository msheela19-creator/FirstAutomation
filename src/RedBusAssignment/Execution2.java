package RedBusAssignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;



public class Execution2 {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://blazedemo.com/");
		
		WebElement ele = driver.findElement(By.name("fromPort"));
		Select sel = new Select(ele);
		sel.selectByIndex(2);
		
		
		WebElement ele1 = driver.findElement(By.name("toPort"));
	    Select sel1 = new Select(ele1);
	    sel1.selectByIndex(2);
	    
	    driver.findElement(By.xpath("//input[@type='submit']")).click();
	    
	    driver.findElement(By.xpath("//input[@type='submit']")).click();
	    
	    driver.findElement(By.id("inputName")).sendKeys("Tom");
	    driver.findElement(By.name("address")).sendKeys("5th c cross, hebbal");
	    driver.findElement(By.id("city")).sendKeys("Bangalore");
	    driver.findElement(By.id("state")).sendKeys("karnataka");
	    driver.findElement(By.id("zipCode")).sendKeys("560087");
	    WebElement card = driver.findElement(By.id("cardType"));
	    Select selcard = new Select(card);
	    		selcard.selectByIndex(2);
	    driver.findElement(By.id("creditCardNumber")).sendKeys("aghddhjfdf");
	    
	    WebElement month = driver.findElement(By.id("creditCardMonth"));
	    
		month.clear();
		month.sendKeys("12");
		
		WebElement year = driver.findElement(By.id("creditCardYear"));
		year.clear();
		year.sendKeys("2024");
		
		WebElement cardholder = driver.findElement(By.id("nameOnCard"));
		cardholder.clear();
		cardholder.sendKeys("tom");
		
		driver.findElement(By.id("rememberMe")).click();
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File perm = new File("./screenshot/execution2.png");
		FileHandler.copy(temp, perm);
		
		
		
		
		
	
		
	}

}
