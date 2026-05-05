package Pom;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegisterScript {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		FileInputStream fis = new FileInputStream("./TestData/register.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String url = prop.getProperty("url");
		String firstname = prop.getProperty("firstname");
		String last = prop.getProperty("last");
		String gmail = prop.getProperty("gmail");
		String pass = prop.getProperty("pass");
		String confirmpass = prop.getProperty("confirmpass");
		
		driver.get(url);
		
		HomePage hp=new HomePage(driver);
		hp.getRegisterLink().click();
		
		RegisterPom rp=new RegisterPom(driver);
		rp.getGender().click();
		rp.getFirstname().sendKeys(firstname);
		rp.getLastname().sendKeys(last);
		rp.getEmailid().sendKeys(gmail);
		rp.getPassWord().sendKeys(pass);
		rp.getConfirmpassword().sendKeys(confirmpass);
		
	
		
		
		
		
	}

}
