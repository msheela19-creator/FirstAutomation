package RedBusAssignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TestExecution1 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//open global 
		driver.get("https://www.globalsqa.com/");
		
		Actions act = new Actions(driver);
		WebElement tester = driver.findElement(By.linkText("Tester’s Hub"));
		act.moveToElement(tester).perform();
		
		
		
	}

}
