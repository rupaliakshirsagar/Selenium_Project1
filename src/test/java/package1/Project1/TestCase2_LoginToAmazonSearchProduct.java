/*package package1.Project1;

import org.testng.annotations.Test;

import Utility.BaseClass;

public class TestCase2_LoginToAmazonSearchProduct extends BaseClass {
	
	@Test
	/*public void loginSearching() throws InterruptedException
	{
	HomePage homepage=new HomePage(driver);
	homepage.hoverOverOnAccountandList(driver);
	homepage.clickOnSignInButton();
	
	
	LoginPage loginpage=new LoginPage(driver);
	loginpage.enterUsername("automationbytanay@gmail.com");
	
	loginpage.clickOnContinue();
	loginpage.enterPassword("Test@001122");
	loginpage.clickOnSignInButton();
	
	//Thread.sleep(3000);
	
	homepage.searchProduct("shoes");
	
	}

}
*/
	//package package1.Project1;

	//import org.testng.annotations.Test;

	//import utility.BaseClass;

	/*public class TestCase2_LoginToAmazonSearch extends BaseClass{
	@Test
	public void loginandsearching() throws InterruptedException
	{
		HomePage homepage= new HomePage(driver);
		homepage.hoverOverOnAccountList(driver);
		homepage.clickToSignIn();
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUsername();
		loginpage.clickOnContinue();
		loginpage.enterPassword();
		loginpage.clickToSignIn();
		
		homepage.SearchingProduct();

		
	}
	}}*/
// bhumika copied


package package1.Project1;

import org.testng.annotations.Test;

public class TestCase2_LoginToAmazonSearchProduct extends Utility.BaseClass{
@Test
public void loginandsearching() throws InterruptedException
{
	HomePage homepage= new HomePage(driver);
	homepage.hoverOverOnAccountList(driver);
	homepage.clickToSignIn();
	
	LoginPage loginpage=new LoginPage(driver);
	loginpage.enterUsername();
	loginpage.clickOnContinue();
	loginpage.enterPassword();
	loginpage.clickToSignIn();
	
	Thread.sleep(10000);
	
	homepage.SearchingProduct();

	
}
}

