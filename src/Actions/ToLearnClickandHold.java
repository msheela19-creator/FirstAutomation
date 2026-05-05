package Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToLearnClickandHold {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
		
		driver.get("https://yonobusiness.sbi.bank.in/yonobusinesslogin");
		
		driver.findElement(By.xpath("(//a[@role='button'])[2]")).click();
		
		driver.findElement(By.id("password")).sendKeys("jjhdhfjd");
		
		WebElement eyeicon = driver.findElement(By.xpath("//img[@src='assets/img/Revamp/icon_eye_close.svg']"));
		
		Actions act = new Actions(driver);
		act.clickAndHold(eyeicon).perform();
		
		
	}
	

}
