package com.automation.factory;

import com.automation.utils.ConfigReader;
import com.microsoft.playwright.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class PlaywrightFactory {
    private static final ThreadLocal<Playwright> tlPlaywright = new ThreadLocal<>();
    private static final ThreadLocal<Browser> tlBrowser = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> tlContext = new ThreadLocal<>();
    private static final ThreadLocal<Page> tlPage = new ThreadLocal<>();
    private static final ThreadLocal<String> tlBrowserName = new ThreadLocal<>();

    public static Page initBrowser(String xmlBrowser, Path authFilePath) {
        String browserName = resolveBrowserName(xmlBrowser);
        tlBrowserName.set(browserName);

        boolean isHeadless = ConfigReader.getBoolean("headless");
        Playwright pw = Playwright.create();
        tlPlaywright.set(pw);

        Browser browser = createBrowserInstance(pw, browserName, isHeadless);
        tlBrowser.set(browser);

        Browser.NewContextOptions contextOptions = new Browser.NewContextOptions();
        if (authFilePath != null && Files.exists(authFilePath)) {
            contextOptions.setStorageStatePath(authFilePath);
        }

        BrowserContext context = browser.newContext(contextOptions);
        tlContext.set(context);

        Page page = context.newPage();
        tlPage.set(page);

        page.setDefaultTimeout(Double.parseDouble(ConfigReader.get("timeout")));
        return page;
    }

    private static String resolveBrowserName(String xmlBrowser) {
        // Priority: 1. CLI (-Dbrowser) -> 2. testng.xml parameter -> 3. config.properties
        String cliBrowser = System.getProperty("browser");
        if (cliBrowser != null && !cliBrowser.isBlank()) return cliBrowser.toLowerCase().trim();
        if (xmlBrowser != null && !xmlBrowser.isBlank()) return xmlBrowser.toLowerCase().trim();
        return ConfigReader.get("browser").toLowerCase().trim();
    }

    public static Browser createBrowserInstance(Playwright pw, String browserName, boolean isHeadless) {
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions().setHeadless(isHeadless);
        return switch (browserName) {
            case "firefox" -> pw.firefox().launch(options);
            case "webkit" -> pw.webkit().launch(options);
            case "chrome" -> pw.chromium().launch(options.setChannel("chrome"));
            case "msedge" -> pw.chromium().launch(options.setChannel("msedge"));
            default -> pw.chromium().launch(options);
        };
    }

    public static Page getPage() { return tlPage.get(); }
    
    public static BrowserContext getContext() { return tlContext.get(); }
    
    public static Browser getBrowser() { return tlBrowser.get(); }
    
    public static String getBrowserName() {
        return tlBrowserName.get() != null ? tlBrowserName.get().toUpperCase() : "CHROMIUM";
    }

    public static void closeAll() {
        try {
            if (tlPage.get() != null) tlPage.get().close();
        } finally {
            try {
                if (tlContext.get() != null) tlContext.get().close();
            } finally {
                try {
                    if (tlBrowser.get() != null) tlBrowser.get().close();
                } finally {
                    try {
                        if (tlPlaywright.get() != null) tlPlaywright.get().close();
                    } finally {
                        tlPage.remove();
                        tlContext.remove();
                        tlBrowser.remove();
                        tlPlaywright.remove();
                        tlBrowserName.remove();
                    }
                }
            }
        }
    }
}
