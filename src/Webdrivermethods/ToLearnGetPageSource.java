package Webdrivermethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetPageSource {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/");
	String url = driver.getCurrentUrl();
	System.out.println(url);
	
	//for capture source code
	String sourcecode = driver.getPageSource();
	System.out.println(sourcecode);
}
}
