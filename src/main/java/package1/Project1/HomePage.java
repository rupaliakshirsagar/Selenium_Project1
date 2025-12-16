/*package package1.Project1;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	 WebDriver driver;
	@FindBy(xpath="//span[@class=\'nav-line-2 \']")
	private WebElement accountList;
	
	@FindBy(xpath="//span[text()='Sign in']")
	private WebElement signin;
	
	@FindBy(id="twotabsearchtextbox")
	private WebElement search;
	
	//now second step
	//writing methods for above elements
	
	public void hoverOverOnAccountandList(WebDriver driver)
	{
		Actions action=new Actions(driver);
		action.moveToElement(accountList).perform();
	}

	public void clickOnSignInButton()
	{
		signin.click();
		
	}
	
	public void searchProduct()
	{
		search.sendKeys("shoes"+Keys.ENTER);
	}
	
	//Step 3
	//Create parameterized constructor
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	

}*/

package package1.Project1;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage 
{
	WebDriver driver;
	@FindBy(xpath="//span[@class='nav-line-2 ']")
	private WebElement accountslist;
	
	@FindBy(xpath="//span[text()='Sign in']")
	private WebElement signin;
	

	@FindBy(id="twotabsearchtextbox")
	private WebElement search;
	
	public void hoverOverOnAccountList(WebDriver driver)
	{
		Actions a1=new Actions(driver);
		a1.moveToElement(accountslist).perform();
	}
	public void clickToSignIn()
	{
		signin.click();
	}
	public void SearchingProduct() throws InterruptedException
	{
		search.sendKeys("Shoes"+Keys.ENTER);
		Thread.sleep(2000);
	}
	
	
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
}



