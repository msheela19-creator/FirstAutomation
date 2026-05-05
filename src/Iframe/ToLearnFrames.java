package Iframe;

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

public class ToLearnFrames {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demo.automationtesting.in/Frames.html");
		
	    driver.switchTo().frame("SingleFrame");
	    driver.findElement(By.xpath("//input[@type='text']")).sendKeys("AUTOMATION");
		
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File perm = new File("./screenshot/frame1.png");
		FileHandler.copy(temp, perm);
		driver.switchTo().defaultContent();
		
		driver.findElement(By.xpath("//a[text()='Iframe with in an Iframe']")).click();
		
		driver.switchTo().parentFrame();
		
		
		//WebElement iframe = driver.findElement(By.xpath("//p[texT()='Your browser does not support iframes']"));
		//WebElement iframe = driver.findElement(By.xpath("//div[@class='container']")); 
		WebElement iframe = driver.findElement(By.xpath("//div[@class='row']"));
		driver.switchTo().frame(iframe);
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("SELENIUM");
		
		TakesScreenshot ts1 = (TakesScreenshot) driver;
		File temp1 = ts1.getScreenshotAs(OutputType.FILE);
		File perm1 = new File("./screenshot/frame2.png");
		FileHandler.copy(temp1, perm1);
		
		
		
		
		
		
		
	}

}
