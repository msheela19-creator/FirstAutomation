package Popups;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ToLearnNotificationsPopups {
public static void main(String[] args) {
	
	//create chromeoptions object
	ChromeOptions opt = new ChromeOptions();
	//call the  method
	opt.addArguments("--disable-notifications");
	//change browser settings
	WebDriver driver = new ChromeDriver(opt);
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

}
}
