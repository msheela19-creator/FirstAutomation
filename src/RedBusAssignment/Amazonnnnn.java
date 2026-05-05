package RedBusAssignment;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Amazonnnnn {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	//to open amazon application
	driver.get("https://www.amazon.in/");
	
	//to enter the data in text search field
	driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone 17 pro");
	//to click on search button
	driver.findElement(By.id("nav-search-submit-button")).click();
	
	//it prints the price
	WebElement element = driver.findElement(By.xpath("//span[text()='Apple']/../../../../..//span[text()='99,900']"));
	System.out.println(element.getText());
	
	
	//to print names of all
	List<WebElement> name = driver.findElements(By.xpath("//span[contains(text(),'iphone 17')]"));
	for(WebElement phone : name) {
		System.out.println(phone.getText());
	}
	
	
	//navigate to other prompt page and the click all checkboxes
	driver.navigate().to("https://demoapps.qspiders.com/ui/alert/prompt?sublist=1");
	
    List<WebElement> promcheckbox = driver.findElements(By.xpath("//input[@type='checkbox']"));
	for(WebElement ele1 : promcheckbox) {
		ele1.click();
	}
	
	
	//single select dropdown
			WebElement drop = driver.findElement(By.id("select3"));
			Select sel = new Select(drop);
			sel.selectByIndex(7);
			
			
  // switch to newtab(www.xyz.com) and handling disabled dropdown
			
			Set<String> allwinids = driver.getWindowHandles();
			for(String id : allwinids)
			{
				driver.switchTo().window(id);
				String url = driver.getCurrentUrl();
				if(url.equals("www.xyz.com"))
				{
					WebElement dropdown = driver.findElement(By.id(" "));
					JavascriptExecutor js = (JavascriptExecutor)driver;
					js.executeScript("arguments[0].removeAttribute('disabled'),dropdown");
					
					Select sel1 = new Select(dropdown);
					sel1.selectByIndex(3);
				}
				
			}
	// Handle disabled textbox
			WebElement textbox = driver.findElement(By.id(" "));
			JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("arguments[0].removeAttribute('disabled'),textbox");
			textbox.sendKeys("data");
			
}
}

//first add data in register properties
//create pompage class- Registerpom...........(right click- source-generate getter and setter-generate getter-generate
//create pompage script-RegisterScript