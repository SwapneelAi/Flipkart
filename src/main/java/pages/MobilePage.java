package pages;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MobilePage extends BasePage {

	public MobilePage() {
		super();
	}

	// Locators
	private static final By MOBILE_LOCATOR = By.xpath("(//div[contains(@class,'r-1xfd6ze')])[3]");
	private static final By MOTOROLA_EDGE60 = By.xpath("//a[contains(@href,'motorola-edge-60')]");
	private static final By MOTOROLA_EDGE60_IMAGES = By
			.xpath("(//div[@class='_1psv1zeb9 _1psv1ze0 _1psv1ze29 _1psv1ze90 _7dzyg24w'])[1]");
	private static final By NEXT_BUTTON = By.xpath("//div[contains(@class,'Vi7peE')]");
	private static final By PREVIOUS_BUTTON = By.xpath("//div[@class='HbzLrW EQzH4H HimXWm']");
	private static final By CLOSE_MOTOROLA_EDGE60_IMAGES = By.xpath("//div[@class='sZ8QIT']");
	private static final By VIDEO = By
			.xpath("(//div[@class='_1psv1zeb9 _1psv1ze0 _1psv1ze29 _1psv1ze90 _7dzyg24w'])[2]");
	private static final By VIDEO_PLAY = By.xpath("//p[@class='bLCxLT TehT15']");
//	private static final By BLUE_MOTOROLA_EDGE60 = By.xpath("(//div[@class='_1psv1zeb9 _1psv1ze0 _7dzyg24w'])[1]");
//	private static final By GREY_MOTOROLA_EDGE60 = By.xpath("(//div[@class='_1psv1zeb9 _1psv1ze0 _7dzyg24w'])[2]");
//	private static final By PINK_MOTOROLA_EDGE60 = By.xpath("(//div[@class='_1psv1zeb9 _1psv1ze0 _7dzyg24w'])[3]");
//	private static final By CHOCHLATE_MOTOROLA_EDGE60 = By.xpath("(//div[@class='_1psv1zeb9 _1psv1ze0 _7dzyg24w'])[4]");
//	private static final By ALL_COLORS = By.xpath("(//div[@class='css-g5y9jx r-150rngu r-18u37iz r-16y2uox r-1wbh5a2 r-lltvgl r-buy8e9 r-agouwx r-2eszeu'])[1]");

	// Action
	public void clickOnMobile() {
		click(MOBILE_LOCATOR);
	}

	public void clickOnMobileModels() {
		System.out.println(" ============== clickOnMobileModels ===============");
		wait.until(ExpectedConditions.elementToBeClickable(MOTOROLA_EDGE60));
		click(MOTOROLA_EDGE60);
	}

	public void clickOnImagesOfMotorola60_NextButton() {
		System.out.println("============= Opening Gallery: Next Button =============");
		// wait.until(ExpectedConditions.elementToBeClickable(MOTOROLA_EDGE60_IMAGES));
		waitForClickable(MOTOROLA_EDGE60_IMAGES).click();
		// click(MOTOROLA_EDGE60_IMAGES);
		int imageCounter = 1;
		while (true) {
			try {
				wait.until(ExpectedConditions.elementToBeClickable(NEXT_BUTTON));
				click(NEXT_BUTTON);
				imageCounter++;

				System.out.println("Viewing Image : " + imageCounter);
				Thread.sleep(1000);
			} catch (NoSuchElementException | StaleElementReferenceException e) {
				System.out.println("Reached last image. Total Images Viewed = " + imageCounter);
				break;
			} catch (Exception e) {
				System.out.println("Gallery navigation completed. Total Images Viewed = " + imageCounter);
				break;
			}
		}
	}

	public void clickOnImagesOfMotorola60_PreviousButton() {
		int count = 0;
		while (true) {
			try {
				WebElement previous = waitForClickable(PREVIOUS_BUTTON);
				previous.click();
				count++;
				System.out.println("Previous Click Count : " + count);
				Thread.sleep(1000);
			} catch (Exception e) {
				System.out.println("Reached First Image");
				break;
			}
		}
	}

	public void clickOnImagesOfMotorola60_CloseButton() throws InterruptedException {
		System.out.println("Closing Gallery");
		waitForClickable(CLOSE_MOTOROLA_EDGE60_IMAGES);
		waitForClickable(CLOSE_MOTOROLA_EDGE60_IMAGES).click();
		Thread.sleep(2000);
		System.out.println("Current URL : " + driver.getCurrentUrl());
		System.out.println("Gallery Closed");
	}

	public void clickOnVideoPic() throws InterruptedException {
		System.out.println("=========== clickOnVideoPic ===========");
		waitForClickable(VIDEO).click();
		waitForClickable(VIDEO_PLAY).click();
		Thread.sleep(35000); // watch video for 10 seconds
		clickOnImagesOfMotorola60_CloseButton();
	}
}