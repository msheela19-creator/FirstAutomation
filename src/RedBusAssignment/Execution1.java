package RedBusAssignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class Execution1 {
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demowebshop.tricentis.com/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		
		driver.findElement(By.xpath("//a[text()='Twitter']")).click();
		
		Set<String> allwindids = driver.getWindowHandles();
		for(String l : allwindids) {
			driver.switchTo().window(l);
		}
		
		driver.findElement(By.xpath("//span[text()='Create account']")).click();
		driver.findElement(By.name("name")).sendKeys("sheela");
	    driver.findElement(By.name("email")).sendKeys("sheela11@gmail.com");
	    Thread.sleep(5000);
	    
	  WebElement drop = driver.findElement(By.id("SELECTOR_1"));
	  Select sel = new Select(drop);
	  sel.selectByIndex(8);
	  
	WebElement drop1 = driver.findElement(By.id("SELECTOR_2"));
	Select sel1 = new Select(drop1);
	sel1.selectByIndex(2);
	
	WebElement drop2 = driver.findElement(By.id("SELECTOR_3"));
	Select sel2 = new Select(drop2);
	sel2.selectByIndex(3);
	
	//Take screenshot
	TakesScreenshot ts = (TakesScreenshot)driver;
	File temp = ts.getScreenshotAs(OutputType.FILE);
	File perm = new File("./screenshot/image2.png");
	FileHandler.copy(temp, perm);
	
	    
		
		
		
	}

}
