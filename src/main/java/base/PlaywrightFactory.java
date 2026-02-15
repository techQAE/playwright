package base;

import com.microsoft.playwright.*;
import java.util.Arrays;

public class PlaywrightFactory {

    private static Playwright playwright;
    private static Browser browser;

    public Page initBrowser() {

        if (playwright == null) {
            playwright = Playwright.create();
        }

        if (browser == null) {
            browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(false)
                            .setSlowMo(50)
                            .setArgs(Arrays.asList("--start-maximized"))
            );
        }
        BrowserContext context = browser.newContext(
                new Browser.NewContextOptions().setViewportSize(null)
        );

        Page page = context.newPage();
        page.setDefaultTimeout(10000);

        return page;
    }

    public void closeBrowser() {
        if (browser != null) {
            browser.close();
            browser = null;
        }
        if (playwright != null) {
            playwright.close();
            playwright = null;
        }
    }
}
