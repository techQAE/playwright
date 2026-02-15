package FinancialPlanning;

import org.testng.Assert;
import org.testng.annotations.Test;
import pom.Dashboard.Dashboard;
import pom.Login.Login;
import pom.enums.ExpenseType;
import pom.enums.IncomeSource;
import pom.enums.MaritalStatus;
import pom.enums.UsersExpenses;
import tests.BaseTest;
import pom.FinancialPlanning.BasicDetails;



public class CreateGoalsTest extends BaseTest {

    @Test(priority = 1, description = "Verifying user login")
    public void userLogin() {
        Login login = new Login(page);
        login.enterEmail(prop.getProperty("username"));
        login.enterPassword(prop.getProperty("password"));
        login.clickLogin();
        Assert.assertTrue(login.isLoginSuccessful(page), "❌ Login was not successful, Dashboard is not visible");
    }

    @Test(priority = 2, description = "Navigating to FP Screen", dependsOnMethods = {"userLogin"})
    public void navigateToFPScreen()  {
        Dashboard dashboard = new Dashboard(page);
        dashboard.choosePlan();
        Assert.assertTrue(dashboard.isFinancialPlanPageVisible(), "❌ Financial Planning screen is not displayed!");
    }

    @Test(priority = 3, description = "setBasicDetails", dependsOnMethods = {"navigateToFPScreen"})
    public void setBasicDetails() {
        BasicDetails details = new BasicDetails(page);
        details.usersMaritalStatus(MaritalStatus.MARRIED);
        details.usersIncomeSource(IncomeSource.SALARY);
        details.usersIncomeFrequency("Monthly");
        details.setIncomeAmount("50000");

        //setUser'sExpenseDetails
        details.usersExpenseType(ExpenseType.Fixed);
        details.userExpenseType(UsersExpenses.Household);
        details.setExpense_Amount("20000");

        //setDateOfBirth
        details.setDob("1990-01-15");
        details.submitBasicDetails();
    }
}