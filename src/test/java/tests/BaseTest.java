package tests;


import base.PlaywrightFactory;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitUntilState;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import utils.ConfigReader;

import java.util.Properties;

public class BaseTest {

    protected Page page;
    protected PlaywrightFactory playwrightFactory;
    protected Properties prop;


    @BeforeClass
    public void setUp() {
        prop = ConfigReader.initProperties();
        playwrightFactory = new PlaywrightFactory();
        page = playwrightFactory.initBrowser();
        page.navigate(
                prop.getProperty("url"),
                new Page.NavigateOptions().setWaitUntil(WaitUntilState.NETWORKIDLE)
        );
    }
    @AfterClass
    public void tearDown() {
        page.pause();
//        page.close();
    }


}

