package utils.iFrame;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Page;

public class SwitchToiFrame {

    private Page page;

    public SwitchToiFrame(Page page) {
        this.page = page;
    }

    public static FrameLocator getIframe(Page page) {
        return page.locator("#content iframe").contentFrame();
    }
    private FrameLocator frame() {
        return page.frameLocator("#content iframe");
    }

}
