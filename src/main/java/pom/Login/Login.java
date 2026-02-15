package pom.Login;
import com.microsoft.playwright.Page;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class Login {

    private Page page;

    // Locators
    private final String emailInput = "input[name='username']";
    private final String passwordInput = "input[name='password']";
    private String loginButton = "button:has-text('login')";
    private static final Logger logger = LogManager.getLogger(Login.class);


    public Login(Page page) {
        this.page = page;
    }


    public void enterEmail(String email) {
        page.click(emailInput);
        page.fill(emailInput, email);
    }

    public void enterPassword(String password) {
        page.fill(passwordInput, password);
    }
    public void clickLogin() {
        page.click(loginButton);
    }

    public boolean isLoginSuccessful(Page page) {
        try {
            page.waitForURL("https://uat-dashboard.fincart.com/Dashboard/");
            logger.info("Login Successful");

            page.waitForTimeout(10000);

            page.keyboard().press("Escape");
            logger.info("Pressed ESC to dismiss popup.");

            return true;

        } catch (Exception e) {
            logger.error("Login failed");
            e.printStackTrace();
            return false;
        }
    }




}
