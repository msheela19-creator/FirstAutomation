package Pom;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnStaleElementRefferenceException {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/alert?sublist=0");
		
		// to click all checkbox
		
		List<WebElement> checkbox = driver.findElements(By.xpath("//input[@type='checkbox']"));
		for(WebElement ele :checkbox) {
			ele.click();
		}
		
		//navigate to other prompt page and the click all checkboxes
		driver.navigate().to("https://demoapps.qspiders.com/ui/alert/prompt?sublist=1");
		
	    List<WebElement> promcheckbox = driver.findElements(By.xpath("//input[@type='checkbox']"));
		for(WebElement ele1 : promcheckbox) {
			ele1.click();
		}
		
		
		
	}

}
