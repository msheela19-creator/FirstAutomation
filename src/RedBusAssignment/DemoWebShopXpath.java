package RedBusAssignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebShopXpath {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		// open the demowebshop.com in maximize mode
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		//Enter computers in search box and click on search
		
		driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("computers");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		
		//navigate to demoapps.qspider.com
		Thread.sleep(2000);
		driver.navigate().to("https://demoapps.qspiders.com/");
		
		//click on UI Testing concepts
		Thread.sleep(2000);
		driver.findElement(By.xpath("//main[@data-aos='zoom-in']")).click();
		
		//click on xpath
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='X Path']")).click();
		
		//click on login1.0
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Login 1.0']")).click();
		
		//Enter the details of login1.0 and click on
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("login1");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("password1");
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.findElement(By.xpath("//input[@type='radio']")).click();
		
		//click on login2.0
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Login 2.0']")).click();
		
		//Enter the details of login2.0 and click on
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("login2");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("password2");
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		driver.findElement(By.xpath("//input[@type='radio']")).click();
		
		//click on login3.0
		Thread.sleep(2000);
		driver.findElement(By.xpath("//section[text()='Login 3.0']")).click();
		
		//Enter the details of login3.0 and click on
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("login3");
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("password3");
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		
		//close the window using quit
		
		driver.quit();
		
		
		
				
	}

}
