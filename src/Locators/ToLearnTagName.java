package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnTagName {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	
	
	// to accessing multiple web elements we use tag name and counts of web elements on web page
	List<WebElement> links = driver.findElements(By.tagName("a"));
    System.out.println(links.size());
    
    //to print all the web elements names of the web page
    
    for(WebElement l : links)
    {
    	System.out.println(l.getText());
    }
    
    
    
	
}
}
