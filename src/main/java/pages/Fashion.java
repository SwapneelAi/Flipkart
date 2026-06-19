package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Fashion extends BasePage {

	private static WebDriver driver;

	// Locators
	private static final By FASHION_ICON = By
			.xpath("(//div[@class='css-g5y9jx r-1awozwy r-1777fci r-6gpygo r-iphfwy r-13zlsnc'])[2]");

	// Action
	public void clickOnFashionIcon() {
		waitForClickable(FASHION_ICON).click();
	}
}
