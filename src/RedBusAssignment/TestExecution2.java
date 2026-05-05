package RedBusAssignment;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TestExecution2 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		// open hdfc.bank
		driver.get("https://www.hdfc.bank.in/");
		driver.navigate().to("https://now.hdfc.bank.in/auth/realms/retail/protocol/openid-connect/auth?response_type=code&client_id=bb-web-client&state=SURaTnpWalBJfi1vVUxGQXY5V1Z3SzBidkZRLkw0b2xHTEp5RUFyQ1FocWFu&redirect_uri=https%3A%2F%2Fnow.hdfc.bank.in%2Fretail-app%2Fselect-context&scope=openid&code_challenge=7ROaRPtBmy-iEtuzolXtNX9N7bRgurc_WjkrjTO-mhM&code_challenge_method=S256&nonce=SURaTnpWalBJfi1vVUxGQXY5V1Z3SzBidkZRLkw0b2xHTEp5RUFyQ1FocWFu");
		
		
		
		// click on login button
		WebElement drop = driver.findElement(By.xpath("//button[@type='button"));
		Select sel = new Select(drop);
		sel.selectByIndex(7);
		
		//driver.findElement(By.xpath("//button[@type='button']")).click();
		
		WebElement ele = driver.findElement(By.id("compatibleBrowsersLink"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		//js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		js.executeScript("arguments[0].scrollIntoView(true)",ele);
		
		
		
		
		
		
		driver.findElement(By.linkText("Know More")).click();
		
		driver.navigate().to("https://www.hdfc.bank.in/security");
	
	
		
		
		}
		
		
		
		
	}

}
