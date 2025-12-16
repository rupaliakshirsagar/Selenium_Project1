/*package package1.Project1;

import org.testng.annotations.Test;

import Utility.BaseClass;

public class TestCase1_LoginToAmazon extends BaseClass {

	@Test
	public void withValidCredentials()
	{
	HomePage homepage=new HomePage(driver);
	homepage.hoverOverOnAccountandList(driver);
	homepage.clickOnSignInButton();
	
	
	LoginPage loginpage=new LoginPage(driver);
	loginpage.enterUsername(driver);
	loginpage.clickOnContinue();
	loginpage.enterPassword(driver);
	loginpage.clickOnSignInButton();
	
	}
}*/

package package1.Project1;


import org.testng.annotations.Test;

public class TestCase1_LoginToAmazon extends Utility.BaseClass//as pan import karu shakto

{
    @Test
    public void withValidCredentials() throws InterruptedException
    {
    	HomePage homepage= new HomePage(driver);
    	homepage.hoverOverOnAccountList(driver);
    	homepage.clickToSignIn();
    	
    	LoginPage loginpage=new LoginPage(driver);
    	loginpage.enterUsername();
    	loginpage.clickOnContinue();
    	loginpage.enterPassword();
    	loginpage.clickToSignIn();
    	
    	
    }
}

