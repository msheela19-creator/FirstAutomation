package RedBusAssignment;

import java.io.File;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyntraSrollandTakescreenshot {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.myntra.com/");
	
		
		
		//JavascriptExecutor js = (JavascriptExecutor)driver;
		//WebElement ele = driver.findElement(By.xpath("//a[text()=' Contact Us ']"));
		//js.executeScript("arguments[0].srollIntoView(false)",ele);
		
		driver.findElement(By.linkText("Contact Us")).click();
		driver.findElement(By.xpath("//input[@class='form-control mobileNumberInput']")).sendKeys("9898989898");
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.findElement(By.xpath("//div[text()='CONTINUE']")).click();
		
		//String timestamp = LocalDateTime.now().toString().replace(":", "-");
		//WebElement ele = driver.findElement(By.xpath("//div[@id ='sec-overlay']"));
		//File temp = ele.getScreenshotAs(OutputType.FILE);
		//File perm = new File("./screenshot/"+timestamp+".png");
		//FileHandler.copy(temp, perm);
		 
		driver.navigate().back();
		
	}

}
