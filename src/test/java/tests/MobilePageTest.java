package tests;

import org.testng.annotations.Test;

import pages.HomePage;
import pages.MobilePage;

public class MobilePageTest extends BaseTest{
	
	@Test
	public void testMobile() throws InterruptedException {
		MobilePage mobilePage = new MobilePage();
		HomePage homePage = new HomePage();
		homePage.closeLoginPopupIfPresent();
		mobilePage.clickOnMobile();
		
		mobilePage.clickOnMobileModels();
		mobilePage.clickOnImagesOfMotorola60_NextButton();
		mobilePage.clickOnImagesOfMotorola60_PreviousButton();
		mobilePage.clickOnImagesOfMotorola60_CloseButton();
		mobilePage.clickOnVideoPic();
	}
} 
