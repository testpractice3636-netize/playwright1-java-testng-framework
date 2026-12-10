package com.automation.base;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.automation.factory.PlaywrightFactory;
import com.automation.utils.ConfigReader;
import com.microsoft.playwright.*;

public class BaseTest1 {
    private static final Path AUTH_FILE = Paths.get("target/auth/saucedemo-auth.json");
    private static final ThreadLocal<String> tlBase64Screenshot = new ThreadLocal<>();

    // Test classes continue calling getPage() & getContext() with zero changes!
    protected Page getPage() {
        return PlaywrightFactory.getPage();
    }

    protected BrowserContext getContext() {
        return PlaywrightFactory.getContext();
    }

    public static String getBrowserName() {
        return PlaywrightFactory.getBrowserName();
    }

    @BeforeSuite(alwaysRun = true)
    public void generateAuthState() throws Exception {
        Files.createDirectories(AUTH_FILE.getParent());
        boolean isHeadless = Boolean.parseBoolean(ConfigReader.get("headless"));
        String browserName = ConfigReader.get("browser").toLowerCase().trim();

        // Reuses PlaywrightFactory's browser launcher (no duplicate switch block!)
        try (Playwright pw = Playwright.create();
             Browser browser = PlaywrightFactory.createBrowserInstance(pw, browserName, isHeadless);
             BrowserContext authContext = browser.newContext()) {

            Page authPage = authContext.newPage();
            authPage.navigate("https://saucedemo.com");
            authPage.locator("#user-name").fill("standard_user");
            authPage.locator("#password").fill("secret_sauce");
            authPage.locator("#login-button").click();
            authPage.waitForURL("**/inventory.html");

            authContext.storageState(new BrowserContext.StorageStateOptions().setPath(AUTH_FILE));
        }
    }

    @Parameters({"browser"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional String xmlBrowser) {
        PlaywrightFactory.initBrowser(xmlBrowser, AUTH_FILE);

        getContext().tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            Path tracesDir = Paths.get("target/traces");
            Path screenshotsDir = Paths.get("target/screenshots");
            Files.createDirectories(tracesDir);
            Files.createDirectories(screenshotsDir);

            String testName = result.getName() + "_" + Thread.currentThread().getId();

            if (result.getStatus() == ITestResult.FAILURE) {
                if (getPage() != null) {
                    byte[] buffer = getPage().screenshot(new Page.ScreenshotOptions()
                            .setPath(screenshotsDir.resolve(testName + ".png"))
                            .setFullPage(true));
                    tlBase64Screenshot.set(Base64.getEncoder().encodeToString(buffer));
                }
                if (getContext() != null) {
                    getContext().tracing().stop(new Tracing.StopOptions()
                            .setPath(tracesDir.resolve(testName + "-trace.zip")));
                }
            } else {
                if (getContext() != null) {
                    getContext().tracing().stop();
                }
            }
        } catch (Exception e) {
            System.err.println("Error saving failure artifacts: " + e.getMessage());
        } finally {
            // Single clean call closes Page -> Context -> Browser -> Playwright & removes ThreadLocals
            PlaywrightFactory.closeAll();
        }
    }

    public static void clearBase64Screenshot() {
        tlBase64Screenshot.remove();
    }

    public static String getBase64Screenshot() {
        return tlBase64Screenshot.get();
    }
}
