package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ToFetchDataFromPropertyFile {
	public static void main(String[] args) throws IOException {
		
		//store the location
		FileInputStream fis = new FileInputStream("./TestData/commondata.properties");
		
		//create file specific object
		
		Properties prop = new Properties();
		
		//Load data to location
		
		prop.load(fis);
		
		//call Read Methods
		
		String url = prop.getProperty("url");
		System.out.println(url);
		
		
		String email = prop.getProperty("email");
		System.out.println(email);
		
		String password = prop.getProperty("password");
		System.out.println(password);
		
		
	}

}
