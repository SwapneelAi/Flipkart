package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import pages.HomePage;


/**
 * HomePageTest — TestNG test class for home page scenarios.
 *
 * Extends {@link BaseTest} to inherit browser setup and teardown.
 * Each @Test method represents one test case from the test plan.
 */
public class HomePageTest extends BaseTest {
	

    // Declare a logger at the class level
    private static final Logger log = LoggerFactory.getLogger(HomePageTest.class);


    // ---------------------------------------------------------------
    // Test cases
    // ---------------------------------------------------------------

    /**
     * TC-01 — Verifies that the home page loads and the product slider
     * is visible to the user.
     *
     * FIX — Assert the return value: The original test called
     * tc01_PageLoadsAndSliderVisible() but never checked its return value,
     * meaning a failed check (returning false) would silently pass in
     * TestNG. Now we pass the result to Assert.assertTrue() so TestNG
     * correctly marks the test as FAILED when the slider is not visible.
     *
     * Test steps (delegated to HomePage):
     *  1. Scroll the slider into the viewport.
     *  2. Wait for the container and active slide to be visible.
     *  3. Assert both elements report isDisplayed() == true.
     *
     * Expected result: slider container and an active slide are both
     * displayed on the page within the configured timeout.
     */
    @Test
    public void tc01_PageLoadsAndSliderVisibleTest() {
        // Instantiate the page object — driver is set up by BaseTest.setup()
        HomePage homePage = new HomePage();
        
        log.info("TC-01: Starting home page slider visibility check");

        // Execute the check and assert the outcome.
        // If the method returns false (or throws), TestNG marks the test FAILED.
        boolean result = homePage.tc01_PageLoadsAndSliderVisible();

        log.info("TC-01: slider visible = {}", result);

        Assert.assertTrue(result, "TC-01 FAILED: Home page slider was not visible within the timeout.");

        log.info("TC-01: PASSED");
    }
  
}