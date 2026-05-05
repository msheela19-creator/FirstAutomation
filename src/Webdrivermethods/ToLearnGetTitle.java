package Webdrivermethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetTitle {
public static void main(String[] args) {
WebDriver driver = new ChromeDriver();
driver.get("https://demowebshop.tricentis.com/");

String url = driver.getCurrentUrl();
System.out.println(url);

//for title verification
String title = driver.getTitle();
if(title.equals("Demo Web Shop"))
	System.out.println("web page is displayed");
else
	System.out.println("web page is not displayed");

}

}
