package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import drivers.DriverFactory;
import drivers.DriverManager;
import utils.ConfigReader;

/**
 * BaseTest — parent class for all TestNG test classes.
 *
 * Handles browser lifecycle:
 *  - @BeforeMethod : reads config, creates a fresh WebDriver, navigates to the URL.
 *  - @AfterMethod  : quits the browser and cleans up the thread-local driver.
 *
 * Every test class extends this instead of managing setup/teardown itself,
 * so a single change here applies across the whole suite.
 */
public class BaseTest {

    // ---------------------------------------------------------------
    // Setup
    // ---------------------------------------------------------------

    /**
     * Runs before each @Test method.
     *
     * 1. Loads properties from the config file (browser, url, etc.).
     * 2. Creates a WebDriver for the configured browser via DriverFactory.
     * 3. Stores it in the thread-local DriverManager so Page Objects can
     *    retrieve it safely in parallel test runs.
     * 4. Maximises the window and navigates to the base URL.
     */
    @BeforeMethod
    public void setup() {
        // Load all key=value pairs from the config file (e.g. config.properties)
        ConfigReader.loadConfig();

        String browser = ConfigReader.getProperty("browser");
        String url     = ConfigReader.getProperty("url");

        System.out.println("Browser : " + browser);
        System.out.println("URL     : " + url);

        // Create a new driver instance for this test method
        WebDriver driver = DriverFactory.createDriver(browser);

        // Store the driver in a ThreadLocal so parallel tests don't share it
        DriverManager.setDriver(driver);

        // Maximise and navigate to the application under test
        DriverManager.getDriver().manage().window().maximize();
        DriverManager.getDriver().get(url);
    }

    // ---------------------------------------------------------------
    // Teardown
    // ---------------------------------------------------------------

    /**
     * Runs after each @Test method, regardless of pass/fail.
     *
     * Quits the browser and removes the driver from the ThreadLocal
     * to prevent memory leaks across the test suite.
     */
    @AfterMethod
    public void tearDown() {
        // Guard against a null driver in case setup() itself failed
        if (DriverManager.getDriver() != null) {
            DriverManager.getDriver().quit();
            DriverManager.removeDriver(); // clears the ThreadLocal reference
        }
    }
}