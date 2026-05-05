package RedBusAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartAssignment {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		//open flipkart in maximize mode
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		
		//print height and width of search text box
		Dimension size = driver.findElement(By.name("q")).getSize();
		System.out.println("Height :" +size.getHeight());
		System.out.println("Width :" +size.getWidth());
		
		//print the existing text  of search text box 
		String attribute = driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']")).getAttribute("placeholder");
		System.out.println(attribute);
		
		//click on login button
		
		driver.findElement(By.xpath("//span[text()='Login']")).click();
		
		//print the color of the Request OTP button
		
		String property = driver.findElement(By.xpath("//button[text()='Request OTP']")).getCssValue("background");
		System.out.println(property);
		
		
		
	}

}
