package testCase;


import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.DataProviders;


public class TC_003_LoginDDT extends BaseClass
{

	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class, groups="regression")
	public void verify_loginDDT(String email, String password, String exp)
	{
		//Home page
			HomePage hp=new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLogin(); //Login link under MyAccount
				
			//Login page
			LoginPage lp=new LoginPage(driver);
			lp.setEmail(email);
			lp.setPassword(password);
			lp.clickLogin(); //Login button
			
			// My Account page (appears only when login is successful)
	      //  MyAccountPage macc = new MyAccountPage(driver);
	       // boolean targetPage = macc.isMyAccountPageExists(); // method returns true if My Account page is visible

	        // My Account page
	        MyAccountPage macc = new MyAccountPage(driver);

	        boolean isLoginSuccess;
	        try {
	            isLoginSuccess = driver.findElement(By.xpath("//a[normalize-space()='Logout']")).isDisplayed();
	        } catch (Exception e) {
	            isLoginSuccess = false;
	        }

	        if (exp.equalsIgnoreCase("Valid")) {
	            if (isLoginSuccess) {
	                macc.clickLogout();
	                Assert.assertTrue(true);
	            } else {
	                Assert.fail();
	            }
	        }

	        if (exp.equalsIgnoreCase("Invalid")) {
	            if (isLoginSuccess) {
	                macc.clickLogout();
	                Assert.fail();
	            } else {
	                Assert.assertTrue(true);
	            }
	        }
	    }
	}