package HandlingDropDowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToLearnSingleSelect {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		
		//single select dropdown
		WebElement drop = driver.findElement(By.id("select3"));
		Select sel = new Select(drop);
		sel.selectByIndex(7);
		
		//to fetch all the options
		List<WebElement> options = driver.findElements(By.id("select3"));
		for(WebElement l : options) {
			
			sel.getOptions();
			System.out.println(l.getText());
			
			boolean check = sel.isMultiple();
			System.out.println(check);
					
		}
		
		
		WebElement state = driver.findElement(By.id("select5"));
		Select sele = new Select(state);
		sele.selectByValue("Karnataka");
		
		
		WebElement city = driver.findElement(By.className("ext-bluxt-sm shadow focus"));
		Select selec = new Select(city);
		selec.selectByValue("Kodagu");
		
		WebElement code = driver.findElement(By.id("country_code"));
		Select select = new Select(code);
		select.selectByValue("+92");
		
	}


}
