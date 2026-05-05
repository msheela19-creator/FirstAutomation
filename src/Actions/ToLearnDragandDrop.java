package Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToLearnDragandDrop {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
		driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
		
	   WebElement frame = driver.findElement(By.xpath("//img[]@alt='The peaks of High Tatras']"));

	   driver.switchTo().frame(frame);
		
		
		WebElement source1 = driver.findElement(By.xpath("//h5[text()='High Tatras']"));
		WebElement target = driver.findElement(By.id("trash"));
		
		Actions act = new Actions(driver);
		act.dragAndDrop(source1, target).perform();
		
		driver.findElement(By.id("dismiss-button-element")).click();
		
		//without using dragAnddrop()
		
	    //act.clickAndHold(source).moveToElement(target).release().perform();
	}

}
