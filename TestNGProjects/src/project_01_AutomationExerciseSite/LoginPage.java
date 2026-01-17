package project_01_AutomationExerciseSite;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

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
		
		WebElement LoginPage=driver.findElement(By.partialLinkText("Login"));
		LoginPage.click();
		System.out.println("Before Test End");
	}
	
	@Test
	public void Login_TS_Login_001()
	{
		System.out.println("Test 001 start");
		WebElement LoginEmail=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'email')]"));
		LoginEmail.sendKeys("automation.demo@testmail.com");
		
		WebElement LoginPassword=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'password')]"));
		LoginPassword.sendKeys("Password@123");
		
		WebElement LoginButton=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/button"));
		LoginButton.click();	
		
		WebElement LoggedInCheck=driver.findElement(By.xpath("//*[@id=\"header\"]//b"));
		System.out.println("TS_Login_001 - Logged in :"+LoggedInCheck.getText());
		
		WebElement LogOut=driver.findElement(By.partialLinkText("Logout"));
		LogOut.click();
		System.out.println("Test 001 end");
	}
	@Test
	public void Login_TS_Login_002()
	{
		System.out.println("Test 002 start");
		WebElement LoginEmail=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'email')]"));
		LoginEmail.sendKeys("automation.demo@testmail.com");
		
		WebElement LoginPassword=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'password')]"));
		LoginPassword.sendKeys("Password@456");
		
		WebElement LoginButton=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/button"));
		LoginButton.click();
		
		WebElement IncorrectMessage=driver.findElement(By.xpath("//*[@id=\"form\"]//p"));
		String Message=IncorrectMessage.getText();
		System.out.println("TS_Login_002 - Message: "+Message);
		System.out.println("Test 002 end");
	}
	@Test
	public void Login_TS_Login_003()
	{
		System.out.println("Test 003 start");
		WebElement LoginEmail=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'email')]"));
		LoginEmail.sendKeys("automation@testmail.com");
		
		WebElement LoginPassword=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'password')]"));
		LoginPassword.sendKeys("Password@123");
		
		WebElement LoginButton=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/button"));
		LoginButton.click();
		
		WebElement IncorrectMessage=driver.findElement(By.xpath("//*[@id=\"form\"]//p"));
		String Message=IncorrectMessage.getText();
		System.out.println("TS_Login_003 - Message: "+Message);
		System.out.println("Test 003 end");
	}
	@Test
	public void Login_TS_Login_004()
	{	
		System.out.println("Test 004 start");
		WebElement LoginEmail=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'email')]"));
		LoginEmail.sendKeys("automation@testmail.com");
		
		WebElement LoginPassword=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'password')]"));
		LoginPassword.sendKeys("Password@456");
		
		WebElement LoginButton=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/button"));
		LoginButton.click();
		
		WebElement IncorrectMessage=driver.findElement(By.xpath("//*[@id=\"form\"]//p"));
		String Message=IncorrectMessage.getText();
		System.out.println("TS_Login_004 - Message: "+Message);
		System.out.println("Test 004 end");
	}
	@Test
	public void Login_TS_Login_005()
	{	
		System.out.println("Test 005 start");
		WebElement LoginEmail=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'email')]"));
		LoginEmail.clear(); //BLANK MailID
		
		WebElement LoginPassword=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'password')]"));
		LoginPassword.sendKeys("Password@123");
		
		WebElement LoginButton=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/button"));
		JavascriptExecutor executor=(JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();", LoginButton);
		
		boolean isInvalid = (Boolean) executor.executeScript( "return arguments[0].validity.valueMissing;", LoginEmail); 
		Assert.assertTrue(isInvalid, "Expected browser to show 'Please fill out this field' for blank password");
		System.out.println("TS_Login_005 - Is Invalid: "+isInvalid);
		System.out.println("Test 005 end");
	}
	@Test
	public void Login_TS_Login_006()
	{	
		System.out.println("Test 006 start");
		WebElement LoginEmail=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'email')]"));
		LoginEmail.sendKeys("automation.demo@testmail.com");
		
		WebElement LoginPassword=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'password')]"));
		LoginPassword.clear();
		
		WebElement LoginButton=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/button"));
		JavascriptExecutor executor=(JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();", LoginButton);
		
		boolean isInvalid = (Boolean) executor.executeScript( "return arguments[0].validity.valueMissing;", LoginPassword); 
		Assert.assertTrue(isInvalid, "Expected");
		System.out.println("TS_Login_006 - Is Invalid: "+isInvalid);
		System.out.println("Test 006 end");
	}
	@Test
	public void Login_TS_Login_007()
	{
		System.out.println("Test 007 start");
		WebElement LoginEmail=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'email')]"));
		LoginEmail.sendKeys("automation.demo");
		
		WebElement LoginPassword=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'password')]"));
		LoginPassword.sendKeys("Password@123");
		
		WebElement LoginButton=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/button"));
		
		JavascriptExecutor executor = (JavascriptExecutor) driver; 
		executor.executeScript("arguments[0].click();", LoginButton); 
		 
		executor.executeScript( "return arguments[0].validity.typeMismatch;", LoginEmail);
		boolean isInvalidEmail = (Boolean) executor.executeScript( "return arguments[0].validity.typeMismatch;", LoginEmail);
		Assert.assertTrue(isInvalidEmail, "Expected '@ missing'");
		
		System.out.println("TS_Login_007 - Is Invalid Email: "+isInvalidEmail);
		System.out.println("Test 007 end");
	}
	@Test
	public void Login_TS_Login_008()
	{
		System.out.println("Test 008 start");
		WebElement LoginEmail=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'email')]"));
		LoginEmail.sendKeys("' OR '1'='1");
		
		WebElement LoginPassword=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'password')]"));
		LoginPassword.sendKeys("' OR '1'='1");
		
		WebElement LoginButton=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/button"));
		
		JavascriptExecutor executor = (JavascriptExecutor) driver; 
		executor.executeScript("arguments[0].click();", LoginButton); 
		 
		executor.executeScript( "return arguments[0].validity.typeMismatch;", LoginEmail);
		boolean isInvalidEmail = (Boolean) executor.executeScript( "return arguments[0].validity.typeMismatch;", LoginEmail);
		Assert.assertTrue(isInvalidEmail, "Expected '@ missing'");
		
		System.out.println("TS_Login_008 - Is Invalid Email: "+isInvalidEmail);
		System.out.println("Test 008 end");
	}
	@Test
	public void Login_TS_Login_009()
	{
		System.out.println("Test 009 start");
		WebElement LoginEmail=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'email')]"));
		LoginEmail.sendKeys("Automation.Demo@testmail.com");
		
		WebElement LoginPassword=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'password')]"));
		LoginPassword.sendKeys("Password@123");
		
		WebElement LoginButton=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/button"));
		LoginButton.click();	
		
		WebElement IncorrectMessage=driver.findElement(By.xpath("//*[@id=\"form\"]//p"));
		String Message=IncorrectMessage.getText();
		System.out.println("TS_Login_009 - Message: "+Message);
		System.out.println("Test 009 end");
	}
	@Test
	public void Login_TS_Login_010()
	{
		System.out.println("Test 010 start");
		WebElement LoginEmail=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'email')]"));
		LoginEmail.sendKeys(" automation.demo@testmail.com ");
		
		WebElement LoginPassword=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/input[contains(@name,'password')]"));
		LoginPassword.sendKeys("Password@123");
		
		WebElement LoginButton=driver.findElement(By.xpath("//div[contains(@class,'login')]/form/button"));
		LoginButton.click();	
		
		WebElement LoggedInCheck=driver.findElement(By.xpath("//*[@id=\"header\"]//b"));
		System.out.println("TS_Login_010 - Logged in :"+LoggedInCheck.getText());
		
		WebElement LogOut=driver.findElement(By.partialLinkText("Logout"));
		LogOut.click();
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
