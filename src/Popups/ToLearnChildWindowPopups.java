package Popups;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnChildWindowPopups {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://shoppersstack.com/products_page/52");
		driver.findElement(By.id("compare")).click();
		Set<String> allwinds = driver.getWindowHandles();
		for(String s : allwinds) {
			driver.switchTo().window(s);
			driver.close();
		}
	}
}
