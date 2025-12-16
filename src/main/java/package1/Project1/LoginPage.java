/*package package1.Project1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	 WebDriver driver;
		@FindBy(name="email")
		private WebElement username;
		
		@FindBy(id="continue")
		private WebElement continueButton;
		@FindBy(id="ap_password")
		private WebElement password;
		
		@FindBy(id="signInSubmit")
		private WebElement signin;
		
		//now second step
		//writing methods for above elements
		
		public void enterUsername(WebDriver driver)
		{
			username.sendKeys("automationbytanay@gmail.com");
		}

		public void clickOnContinue()
		{
			continueButton.click();
		}
		public void enterPassword(WebDriver driver)
		{
			password.sendKeys("Test@001122");
		}

		public void clickOnSignInButton()
		{
			signin.click();
		}
		
		
		//Step 3
		//Create parameterized constructor
		
		public LoginPage(WebDriver driver)
		{
			PageFactory.initElements(driver, this);
		}
}*/
//.................bhumika

 
 package package1.Project1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;
	@FindBy(name="email")
	private WebElement username;
	
	@FindBy(id="continue")
	private WebElement continuebutton;


	@FindBy(name="password")
	private WebElement password;
	
	@FindBy(id="signInSubmit")
	private WebElement signin;
	
	
	public void enterUsername()
	{
		username.sendKeys("automationbytanay@gmail.com");
	}
	public void clickOnContinue()
	{
		continuebutton.click();
	}
	public void enterPassword() throws InterruptedException 
	{
		password.sendKeys("Test@001122");
	}
	public void clickToSignIn() throws InterruptedException
	{
		signin.click();
		//Thread.sleep(15000);

	}
	
	
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
}
 
 
 


		
		
		
	