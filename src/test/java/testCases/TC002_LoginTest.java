package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {
  @Test
  public void verify_Login() throws InterruptedException {
	  logger.info("Starting TC002_LoginTest");
	  
	  HomePage hp = new HomePage(driver);
	  hp.clickAccountBtn();
	  hp.clickLoginPage();
	  LoginPage lp = new LoginPage(driver);
	  lp.setLoginEmail(p.getProperty("email"));
	  Thread.sleep(3000);
	  lp.setLoginPassword(p.getProperty("password"));
	  Thread.sleep(3000);
	  lp.LoginBtn();
	  Thread.sleep(3000);

	  logger.info("Test Executed");
	  
  }
}
