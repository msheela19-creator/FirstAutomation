package windowmethod;

import java.awt.Point;
import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetPosition {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.flipkart.com/");
	
	org.openqa.selenium.Point coordinates = driver.manage().window().getPosition();
	System.out.println(coordinates);
	System.out.println(coordinates.getX());
	System.out.println(coordinates.getY());

}
}
