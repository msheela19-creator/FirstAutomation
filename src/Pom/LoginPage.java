package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	//decalaration
	@FindBy(id = "Email")
	private WebElement EmailText;
	
	public WebElement getEmailText() {
		return EmailText;
	}

	public WebElement getPasswordTexT() {
		return PasswordTexT;
	}

	public WebElement getLoginButton() {
		return LoginButton;
	}

	@FindBy(id = "Password")
	private WebElement PasswordTexT;
	
	@FindBy(xpath = "submit")
	private WebElement LoginButton;
	
	//initialization
	public LoginPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver,this);
		
	}
	
	
	
	

}
