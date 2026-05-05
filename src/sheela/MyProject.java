package sheela;

import java.io.ObjectInputStream.GetField;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyProject {
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		
		
		 String url = driver.getCurrentUrl();
		 System.out.println(url);
		 
		 
		  String title = driver.getTitle();
		  System.out.println(title);
		  Object amazon;
		  if(title.equals("amazon"))
		  System.out.println("Amazon displayed");
		  else
			  System.out.println("Amazon none");
		  
		  
		  
		  String sourcecode = driver.getPageSource();
		  System.out.println(sourcecode);
		  
		  
		  driver.manage().window().maximize();
		  driver.manage().window().minimize();
		  driver.manage().window().fullscreen();
		  
		  Dimension size = driver.manage().window().getSize();
		  System.out.println(size);	  
		  System.out.println(size.getHeight());
		  System.out.println(size.getWidth());
		  
		  
		  driver.manage().window().setSize(new Dimension(500, 800));
		  
		  
		  
		  
		  
		  
	}
	


}
