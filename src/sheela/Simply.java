package sheela;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Simply {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		
		
		driver.get("https://shoppersstack.com/products_page/51");
		
		
	   // String url = driver.getCurrentUrl();
	    //System.out.println(url);
	    
	   // String title = driver.getTitle();
	   // System.out.println(title);
	    
	   // String source = driver.getPageSource();
	   // System.out.println(source);
	    
	    
	    
	}

}
