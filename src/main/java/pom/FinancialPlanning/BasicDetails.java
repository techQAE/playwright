package pom.FinancialPlanning;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pom.enums.ExpenseType;
import pom.enums.IncomeSource;
import pom.enums.MaritalStatus;
import pom.enums.UsersExpenses;

public class BasicDetails {
    private Page page;
    private static final Logger logger = LogManager.getLogger(BasicDetails.class);

    public BasicDetails(Page page) {
        this.page = page;
    }

    private FrameLocator frame() {
        return page.frameLocator("#content iframe");
    }
    public void usersMaritalStatus(MaritalStatus status){
        frame().locator("svg").first().click();
        frame().getByText(status.getUiText(),
                new FrameLocator.GetByTextOptions().setExact(true)).click();
        logger.info("Marital Status selected: {}", status);
    }
    public void usersIncomeSource(IncomeSource incomeSource){
        frame().locator("svg").nth(2).click();
        frame().getByText(incomeSource.getUiText(),
                new FrameLocator.GetByTextOptions().setExact(true)).click();
        logger.info("Income Source selected: {}", incomeSource);
    }
    public void usersIncomeFrequency(String frequency){
        frame().locator("svg").nth(3).click();
        frame().getByText(frequency,
                new FrameLocator.GetByTextOptions().setExact(true)).click();
        logger.info("Income Frequency selected: {}", frequency);
    }
    public void setIncomeAmount(String amount) {
        try {
            frame().locator("input[name='incomeList.0.amount']").click();
            frame().locator("input[name='incomeList.0.amount']").fill(amount);
            logger.info("Entered amount: " + amount);
        } catch (Exception e) {
            logger.error("Failed to set Amount", e);
            throw new RuntimeException("Failed to enter Amount: " + amount, e);
        }
    }
    public void usersExpenseType(ExpenseType type){
        frame().locator("svg").nth(5).click();
        frame().getByText(type.uiText(), new FrameLocator.GetByTextOptions().setExact(true)).click();
        logger.info("Expense Type selected: {}", type);
    }
    public void userExpenseType(UsersExpenses type){
        frame().locator(".c-jzzFSq.c-PJLV.container-fluid.mx-auto > .c-hwnjiv > div:nth-child(2) > .c-knlxer > .css-b62m3t-container > .css-1n1vin2 > .css-1wy0on6 > .css-1xc3v61-indicatorContainer > .css-8mmkcg").click();
        logger.info("Clicked on Expense Type dropdown");
        frame()
                .getByText(type.getUiText(), new FrameLocator.GetByTextOptions().setExact(true))
                .click();        logger.info("Selected Expense Type: {}", type);

    }
    public void setExpense_Amount(String expense_amount){
        try{
            frame().locator("input[name='expenseList.0.amount']").click();
            frame().locator("input[name='expenseList.0.amount']").fill(expense_amount);
            logger.info("Filled Expense Amount ");
        }catch (Exception e){
            logger.error("Failed to set Expense Amount", e);
            throw new RuntimeException("Failed to enter Expense Amount: " + expense_amount, e);
        }
    }
    public void setDob(String dob){
        FrameLocator frame = page.locator("#content iframe").contentFrame();
        logger.info("Switched to iframe");
        Locator dobInput = frame.locator("input[name='dob']");
        dobInput.click();
        dobInput.fill(dob);
    }
    public void submitBasicDetails(){
        FrameLocator frame = page.locator("#content iframe").contentFrame();
        logger.info("Switched to iframe");
        frame.locator("button:has-text('Submit')").click();
        logger.info("Clicked on Submit button");
    }
}





