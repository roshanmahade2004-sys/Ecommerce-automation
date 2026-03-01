package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.MainPage;

public class MainTest extends BaseTest {

    @Test
    public void verifyPageLoad(){
        MainPage page = new MainPage(driver);
        Assert.assertTrue(page.isPageLoaded());
    }
}
