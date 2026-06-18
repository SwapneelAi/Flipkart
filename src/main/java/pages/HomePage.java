package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HomePage extends BasePage {
	
    private static final Logger log = LoggerFactory.getLogger(HomePage.class);

	public HomePage() {
		super();
	}

	// Locators
	private static final By CONTAINER = By.id("slot-list-container");
	private static final By SWIPER_CONTAINER = By.xpath("(//div[contains(@class,'hKE1H7')]//div[contains(@class,'P56aSK')])[1]");
	private static final By BANNER_IMAGE = By.xpath("(//img[contains(@src,'fk-p-flap') and contains(@style,'opacity:1')])[1]");

	/**
	 * Login popup close button. From live DOM:
	 * <span role="button" class="b3wTlE">✕</span>
	 */
	private static final By POPUP_CLOSE = By.xpath("//span[@role='button' and contains(@class,'b3wTlE')]");
	
	private static final By 	ALL_SLIDERS = By.xpath("//div[contains(@class,'pU9R5m')]");
	private static final By SLIDER_LINK    = By.tagName("a");

	// Actions
	/**
	 * Closes the Flipkart login popup if it appears after page load.
	 *
	 * The modal overlays the entire page and blocks all interactions beneath it, so
	 * it must be dismissed before slider checks run.
	 *
	 * Uses a short 3-second wait intentionally: - Fast when popup is absent (no
	 * wasted time) - Catches it when present without a long delay - try/catch
	 * ensures a missing popup never fails the test
	 */
	public void closeLoginPopupIfPresent() {
		try {
			WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
			WebElement closeBtn = shortWait.until(ExpectedConditions.elementToBeClickable(POPUP_CLOSE));
			closeBtn.click();
			System.out.println("[Popup] Login popup detected and closed.");
		} catch (Exception e) {
			System.out.println("[Popup] No login popup found, continuing.");
		}
	}
	

	public boolean tc01_PageLoadsAndSliderVisible() {
		// Step 1: dismiss the login modal before anything else
		closeLoginPopupIfPresent();
		// Step 2: scroll slider into viewport (uses waitForVisibility internally)
		scrollIntoView(CONTAINER);

		try {
			// Step 3: wait for the outer slider container
			WebElement container = wait.until(ExpectedConditions.visibilityOfElementLocated(CONTAINER));

			// Step 4: wait for the first individual slide
			WebElement slide = wait.until(ExpectedConditions.visibilityOfElementLocated(SWIPER_CONTAINER));

			// Step 5: wait for the actual banner image to finish loading
			// (Flipkart lazy-loads images; opacity transitions from 0 → 1 on load)
			WebElement bannerImage = wait.until(ExpectedConditions.visibilityOfElementLocated(BANNER_IMAGE));

			// Step 6: assert all three are truly displayed
			check("TC-01", "Slider outer container (ThdfW9) is displayed", container.isDisplayed());
			check("TC-01", "First slide (P56aSK) is displayed", slide.isDisplayed());
			check("TC-01", "First banner image is loaded and visible", bannerImage.isDisplayed());

			return true;

		} catch (Exception e) {
			System.out.println("[TC-01] Exception caught: " + e.getMessage());
			return false;
		}
	}
	
	public void check(String tcId, String msg, boolean condition) {
		if (!condition) {
			throw new AssertionError("[" + tcId + "] " + msg);
		}else {
			System.out.println("Sliders are visible");
		}
	}

}