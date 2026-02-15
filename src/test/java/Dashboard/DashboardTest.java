package Dashboard;

import com.microsoft.playwright.Page;
import org.testng.Assert;
import org.testng.annotations.Test;
import pom.Dashboard.Dashboard;
import tests.BaseTest;

public class DashboardTest extends BaseTest {
    @Test(priority = 1, description = "Verify Dashboard ")
    public void verifyDashboardAssertions() {
        Dashboard dash = new Dashboard(page);
        dash.choosePlan();
    }
    @Test(priority = 2, description = "Verify isFPScreenDisplayed")
    public void isFPScreenDisplayed() throws InterruptedException {
        Dashboard dash = new Dashboard(page);
        Assert.assertTrue(dash.isFinancialPlanPageVisible(), "Financial Planning screen is not displayed!");
    }
}
