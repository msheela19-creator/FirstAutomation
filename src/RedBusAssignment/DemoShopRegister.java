package RedBusAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoShopRegister {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		//to click on register link
		
		driver.findElement(By.linkText("Register")).click();
		
		driver.findElement(By.id("gender-female")).click();
		driver.findElement(By.name("FirstName")).sendKeys("sheela");
		driver.findElement(By.name("LastName")).sendKeys("m");
		driver.findElement(By.name("Email")).sendKeys("msheela@gmail.com");
		
		driver.findElement(By.name("Password")).sendKeys("sheela123");
		driver.findElement(By.name("ConfirmPassword")).sendKeys("sheela123");
		
		driver.findElement(By.id("register-button")).click();
		
		
		
	}

}
