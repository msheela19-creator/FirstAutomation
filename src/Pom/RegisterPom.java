package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPom {
	//declaration
	
	@FindBy(id = "gender-female")
	private WebElement Gender;
	
	@FindBy(id = "FirstName")
	private WebElement Firstname;
	
	@FindBy(id = "LastName")
	private WebElement Lastname;
	
	@FindBy(id = "Email")
	private WebElement Emailid;
	
	@FindBy(id = "Password")
	private WebElement PassWord;
	
	
	 @FindBy(id = "ConfirmPassword")
	 private WebElement Confirmpassword;
	 
	 @FindBy(id = "register-button")
	 private WebElement Register;
	 
	 
	 //initialization
	 
	 public RegisterPom(WebDriver driver) {
		// TODO Auto-generated constructor stub
		 PageFactory.initElements(driver,this);
		 
	}


	 public WebElement getGender() {
		 return Gender;
	 }


	 public WebElement getFirstname() {
		 return Firstname;
	 }


	 public WebElement getLastname() {
		 return Lastname;
	 }


	 public WebElement getEmailid() {
		 return Emailid;
	 }


	 public WebElement getPassWord() {
		 return PassWord;
	 }


	 public WebElement getConfirmpassword() {
		 return Confirmpassword;
	 }


	 public WebElement getRegister() {
		 return Register;
	 }
	 
	 
	
	

}
