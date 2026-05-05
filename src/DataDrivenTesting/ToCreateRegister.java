package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToCreateRegister {
	
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		FileInputStream fis = new FileInputStream("./TestData/register.properties");
		Properties prop = new Properties();
		prop.load(fis);
	 	
	   String url = prop.getProperty("url");
	   String first = prop.getProperty("firstname");
	   System.out.println(first);
	   String last = prop.getProperty("last");
	   String gmail = prop.getProperty("gmail");
	   String pass = prop.getProperty("pass");
	   String confirmpass = prop.getProperty("confirmpass");
	   
	   driver.get(url);
	   driver.findElement(By.linkText("Register")).click();
	   driver.findElement(By.id("gender-female")).click();
	   
	   driver.findElement(By.id("FirstName")).sendKeys(first);
	   driver.findElement(By.id("LastName")).sendKeys(last);
	   driver.findElement(By.id("Email")).sendKeys(gmail);
	   driver.findElement(By.id("Password")).sendKeys(pass);
	   driver.findElement(By.id("ConfirmPassword")).sendKeys(confirmpass);
	   driver.findElement(By.id("register-button")).click();
	   
	  
	}

}
