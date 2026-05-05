package Pom;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import net.bytebuddy.asm.Advice.This;

public class HomePage {
	
	//declaration
	
	@FindBy(linkText = "Register")
	private WebElement RegisterLink;
	
	@FindBy(linkText = "Log in")
	private WebElement LoginLink;
	
	@FindBy(id = "small-searchterms")
	private WebElement SearchTextField;
	
	@FindBy(xpath = "submit")
	private WebElement SearchButton;
	
	
	//initialization
	
	public HomePage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver,this);
		
	}


	public WebElement getRegisterLink() {
		return RegisterLink;
	}


	public WebElement getLoginLink() {
		return LoginLink;
	}


	public WebElement getSearchTextField() {
		return SearchTextField;
	}


	public WebElement getSearchButton() {
		return SearchButton;
	}
	
	//call getter methods
	
	

}
