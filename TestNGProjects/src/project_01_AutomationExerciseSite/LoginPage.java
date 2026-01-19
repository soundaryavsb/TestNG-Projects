package project_01_AutomationExerciseSite;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import project_01_POM.LoginPagePOM;

public class LoginPage {
	WebDriver driver;
	
	@BeforeMethod
	public void LaunchChrome()
	{
		System.out.println("Before Test Start");
		System.setProperty("webdriver.chrome.driver", "C:\\WebDriver\\chrome Driver\\chromedriver-win32\\chromedriver.exe");
		driver=new ChromeDriver();
		driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();
		
		LoginPagePOM pom=new LoginPagePOM();
		PageFactory.initElements(driver, pom);
		pom.naviagateLoginPage.click();
		System.out.println("Before Test End");
	}
	
	@Test
	public void Login_TS_Login_001()
	{
		System.out.println("Test 001 start");
		
		LoginPagePOM pom=new LoginPagePOM();
		PageFactory.initElements(driver, pom);
		
		pom.LoginEmail.sendKeys("automation.demo@testmail.com");
		pom.LoginPassword.sendKeys("Password@123");
		pom.LoginButton.click();	
		
		System.out.println("TS_Login_001 - Logged in :"+pom.LoggedInCheck.getText());
		
		pom.LogOut.click();
		
		System.out.println("Test 001 end");
	}
	@Test
	public void Login_TS_Login_002()
	{
		System.out.println("Test 002 start");
		
		LoginPagePOM pom=new LoginPagePOM();
		PageFactory.initElements(driver, pom);
		
		pom.LoginEmail.sendKeys("automation.demo@testmail.com");
		pom.LoginPassword.sendKeys("Password@456");
		pom.LoginButton.click();
				
		String Message=pom.IncorrectMessage.getText();
		System.out.println("TS_Login_002 - Message: "+Message);
		System.out.println("Test 002 end");
	}
	@Test
	public void Login_TS_Login_003()
	{
		System.out.println("Test 003 start");
		
		LoginPagePOM pom=new LoginPagePOM();
		PageFactory.initElements(driver, pom);
		
		pom.LoginEmail.sendKeys("automation@testmail.com");
		pom.LoginPassword.sendKeys("Password@123");
		pom.LoginButton.click();
		
		String Message=pom.IncorrectMessage.getText();
		System.out.println("TS_Login_003 - Message: "+Message);
		System.out.println("Test 003 end");
	}
	@Test
	public void Login_TS_Login_004()
	{	
		System.out.println("Test 004 start");
		
		LoginPagePOM pom=new LoginPagePOM();
		PageFactory.initElements(driver, pom);
		
		pom.LoginEmail.sendKeys("automation@testmail.com");
		pom.LoginPassword.sendKeys("Password@456");
		pom.LoginButton.click();
		
		String Message=pom.IncorrectMessage.getText();
		System.out.println("TS_Login_004 - Message: "+Message);
		System.out.println("Test 004 end");
	}
	@Test
	public void Login_TS_Login_005()
	{	
		System.out.println("Test 005 start");
		
		LoginPagePOM pom=new LoginPagePOM();
		PageFactory.initElements(driver, pom);
		
		pom.LoginEmail.clear(); //BLANK MailID
		pom.LoginPassword.sendKeys("Password@123");
		
		JavascriptExecutor executor=(JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();", pom.LoginButton);
		
		boolean isInvalid = (Boolean) executor.executeScript( "return arguments[0].validity.valueMissing;", pom.LoginEmail); 
		Assert.assertTrue(isInvalid, "Expected browser to show 'Please fill out this field' for blank password");
		System.out.println("TS_Login_005 - Is Invalid: "+isInvalid);
		System.out.println("Test 005 end");
	}
	@Test
	public void Login_TS_Login_006()
	{	
		System.out.println("Test 006 start");
		
		LoginPagePOM pom=new LoginPagePOM();
		PageFactory.initElements(driver, pom);
		
		pom.LoginEmail.sendKeys("automation.demo@testmail.com");
		pom.LoginPassword.clear(); //BLANK Password
		
		JavascriptExecutor executor=(JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();", pom.LoginButton);
		
		boolean isInvalid = (Boolean) executor.executeScript( "return arguments[0].validity.valueMissing;", pom.LoginPassword); 
		Assert.assertTrue(isInvalid, "Expected");
		System.out.println("TS_Login_006 - Is Invalid: "+isInvalid);
		System.out.println("Test 006 end");
	}
	@Test
	public void Login_TS_Login_007()
	{
		System.out.println("Test 007 start");
		
		LoginPagePOM pom=new LoginPagePOM();
		PageFactory.initElements(driver, pom);
		
		pom.LoginEmail.sendKeys("automation.demo");
		pom.LoginPassword.sendKeys("Password@123");
		
		JavascriptExecutor executor = (JavascriptExecutor) driver; 
		executor.executeScript("arguments[0].click();", pom.LoginButton); 
		 
		executor.executeScript( "return arguments[0].validity.typeMismatch;", pom.LoginEmail);
		boolean isInvalidEmail = (Boolean) executor.executeScript( "return arguments[0].validity.typeMismatch;", pom.LoginEmail);
		Assert.assertTrue(isInvalidEmail, "Expected '@ missing'");
		
		System.out.println("TS_Login_007 - Is Invalid Email: "+isInvalidEmail);
		System.out.println("Test 007 end");
	}
	@Test
	public void Login_TS_Login_008()
	{
		System.out.println("Test 008 start");
		
		LoginPagePOM pom=new LoginPagePOM();
		PageFactory.initElements(driver, pom);
		
		pom.LoginEmail.sendKeys("' OR '1'='1");
		pom.LoginPassword.sendKeys("' OR '1'='1");
		
		JavascriptExecutor executor = (JavascriptExecutor) driver; 
		executor.executeScript("arguments[0].click();", pom.LoginButton); 
		 
		executor.executeScript( "return arguments[0].validity.typeMismatch;", pom.LoginEmail);
		boolean isInvalidEmail = (Boolean) executor.executeScript( "return arguments[0].validity.typeMismatch;", pom.LoginEmail);
		Assert.assertTrue(isInvalidEmail, "Expected '@ missing'");
		
		System.out.println("TS_Login_008 - Is Invalid Email: "+isInvalidEmail);
		System.out.println("Test 008 end");
	}
	@Test
	public void Login_TS_Login_009()
	{
		System.out.println("Test 009 start");
		
		LoginPagePOM pom=new LoginPagePOM();
		PageFactory.initElements(driver, pom);
		
		pom.LoginEmail.sendKeys("Automation.Demo@testmail.com");
		pom.LoginPassword.sendKeys("Password@123");
		pom.LoginButton.click();	
		
		String Message=pom.IncorrectMessage.getText();
		System.out.println("TS_Login_009 - Message: "+Message);
		System.out.println("Test 009 end");
	}
	@Test
	public void Login_TS_Login_010()
	{
		System.out.println("Test 010 start");
		
		LoginPagePOM pom=new LoginPagePOM();
		PageFactory.initElements(driver, pom);
		pom.LoginEmail.sendKeys(" automation.demo@testmail.com ");
		pom.LoginPassword.sendKeys("Password@123");
		pom.LoginButton.click();	
		
		System.out.println("TS_Login_010 - Logged in :"+pom.LoggedInCheck.getText());
		
		pom.LogOut.click();
		System.out.println("Test 010 end");
	}
	@AfterMethod
	public void quitBrowser() throws InterruptedException
	{
		System.out.println("After Test start");
		Thread.sleep(2000);
		driver.quit();
		System.out.println("After Test end");
	}	
}