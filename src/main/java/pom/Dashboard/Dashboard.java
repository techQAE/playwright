    package pom.Dashboard;

    import com.microsoft.playwright.Frame;
    import com.microsoft.playwright.FrameLocator;
    import com.microsoft.playwright.Locator;
    import com.microsoft.playwright.Page;
    import com.microsoft.playwright.options.AriaRole;
    import com.microsoft.playwright.options.WaitForSelectorState;
    import org.apache.logging.log4j.LogManager;
    import org.apache.logging.log4j.Logger;
    import utils.WaitUtils.Waits;

    public class Dashboard {
        private Page page;
        private Locator planButton;
        private Locator financialPlanMenu;
        private static final Logger logger = LogManager.getLogger(Dashboard.class);

        public Dashboard(Page page) {
            this.page = page;
            this.planButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Plan"));
            this.financialPlanMenu = page.locator("div[role='menuitem'][data-radix-collection-item]:has-text(\"Financial Plan\")");
        }


        public void choosePlan() {
            try {
                Locator planButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Plan").setExact(true));
                Locator financialPlanMenu = page.locator("div[role='menuitem'][data-radix-collection-item]:has-text(\"Financial Plan\")");

                Waits.waitUntilElementIsVisible(planButton);
                planButton.click();
                Waits.waitUntilElementIsVisible(financialPlanMenu);
                financialPlanMenu.click();
            } catch (Exception e) {
                logger.error("Error while clicking Plan or Financial Plan: " + e.getMessage());
            }
        }
        public boolean isFinancialPlanPageVisible() {
            try {
                Locator iframeLocator = page.locator("#content iframe");
                iframeLocator.waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(10000)
                );
                FrameLocator frame = page.frameLocator("#content iframe");

                frame.getByText("Your Vision, Our Strategy: ").waitFor(new Locator.WaitForOptions()
                        .setState(WaitForSelectorState.VISIBLE)
                        .setTimeout(10000)
                );
                logger.info("Navigated to Generate FP Plan!");
                frame.getByText("Create New Goal").click();
            } catch (Exception e) {
                logger.error("Error while checking Financial Plan page visibility: " + e.getMessage());
                return false;
            }
            return true;
        }





    }
