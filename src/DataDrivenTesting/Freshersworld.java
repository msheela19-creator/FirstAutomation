package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Freshersworld {
public static void main(String[] args) throws IOException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	FileInputStream fis = new FileInputStream("./TestData/frreshworld.properties");
	Properties prop = new Properties();
	prop.load(fis);
	String url = prop.getProperty("url");
	
	driver.get(url);
	

	
	
}
}
