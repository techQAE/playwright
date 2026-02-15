package tests.Login;
import com.microsoft.playwright.Page;
import org.testng.Assert;
import org.testng.annotations.Test;
import pom.Login.Login;
import tests.BaseTest;

public class LoginTest extends BaseTest {

        @Test(priority = 1 , description = "Verify login with valid credentials")
        public void verifyLoginWithValidCredentials() {

            Login login = new Login(page);
            String currentUrl = page.url();
            Assert.assertTrue(
                    currentUrl.contains("Login"),
                    "❌ Login page URL is incorrect. Actual URL: " + currentUrl
            );

            login.enterEmail(prop.getProperty("username"));
            login.enterPassword(prop.getProperty("password"));
            login.clickLogin();

            page.waitForLoadState();

            Assert.assertFalse(
                    page.url().contains("login"),
                    "❌ Login failed: still on login page"
            );
        }

        @Test(priority = 2,dependsOnMethods = {"verifyLoginWithValidCredentials"})
        public void isOnDashboard() {
            Login login = new Login(page);
            Assert.assertTrue(login.isLoginSuccessful(page),
                    "❌ Login was not successful, Dashboard is not visible"
            );
        }

    }

