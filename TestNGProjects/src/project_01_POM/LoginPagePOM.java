package project_01_POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPagePOM {
 
	//Navigate to the Login page
	@FindBy(partialLinkText = "Login")
	public WebElement naviagateLoginPage;
	
	@FindBy(xpath = "//div[contains(@class,'login')]/form/input[contains(@name,'email')]")
	public WebElement LoginEmail;
	
	@FindBy(xpath = "//div[contains(@class,'login')]/form/input[contains(@name,'password')]")
	public WebElement LoginPassword;
	
	@FindBy(xpath = "//div[contains(@class,'login')]/form/button")
	public WebElement LoginButton;
	
	//Check the page is in the home page after Login
	@FindBy(xpath = "//*[@id=\"header\"]//b")
	public WebElement LoggedInCheck;
	
	//Logout after login
	@FindBy(partialLinkText = "Logout")
	public WebElement LogOut;
	
	//Incorrect user name or Password message
	@FindBy(xpath ="//*[@id='form']//p")
	public WebElement IncorrectMessage;
	
	}
