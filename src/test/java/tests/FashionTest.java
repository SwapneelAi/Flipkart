package tests;

import org.testng.annotations.Test;

import pages.Fashion;
import pages.HomePage;

public class FashionTest extends BaseTest{
	
	@Test
	public void testFashion() {
		HomePage homepage = new HomePage();
		Fashion fashion = new Fashion();
		homepage.closeLoginPopupIfPresent();
		fashion.clickOnFashionIcon();
	}

}
