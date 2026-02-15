package utils.WaitUtils;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class Waits {

    private static final int DEFAULT_TIMEOUT = 30000;


    private Waits() {
        // prevent object creation
    }

    public static void waitForVisible(Page page, String locator) {
        page.waitForSelector(
                locator,
                new Page.WaitForSelectorOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(DEFAULT_TIMEOUT)
        );
    }

    public static void waitUntilElementIsVisible(Locator locator) {
        locator.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(DEFAULT_TIMEOUT)
        );
    }


}
