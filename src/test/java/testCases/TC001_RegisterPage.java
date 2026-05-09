package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;

public class TC001_RegisterPage extends BaseClass {
  
	
	@Test
	void registerOperation() throws InterruptedException {
		logger.info("Test started");
		HomePage hp = new HomePage(driver);
		logger.info("Clicking My account");
		hp.clickAccountBtn();
		logger.info("Clicking Register");
		hp.clickRegisterPage();
		Thread.sleep(6000);
		
		RegistrationPage rp = new RegistrationPage(driver);
		logger.info("Entering registration details:");
		rp.setFName("Mohammed");
		rp.setLName("Fathimunnisa");
		rp.setEmail("abcde@gmail.com");
		rp.setTelephone("1234567889");
		rp.setPassword("abc123");
		rp.setConfirm("abc123");
		logger.info("Clicking radio button");
		rp.clickRadio();
		logger.info("Clicking checkbox");
		rp.clickChecbox();
		logger.info("Submitting form");
		rp.clickContinue();
		logger.info("Test completed");

	}
}
