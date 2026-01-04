import base.BaseTest;
import base.TestBase;
import llmsetup.DomSnapshotService;
import llmsetup.LLMClient;
import llmsetup.OpenAiLLMClient;
import llmsetup.SelfHealingLocator;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CreateAccountPage;
import pages.HomePage;
import pages.MyAccountPage;
import pages.SignInPage;

import java.time.Duration;
import java.util.List;


public class LoginTest extends TestBase {


    @Test
    public void loginPromptDriven() {
        driver.get("https://www.automationpractice.pl");
        HomePage home = new HomePage(driver, wait, healer);
        SignInPage signIn = home.clickSignIn();
        MyAccountPage account = signIn.login("mike356@gmail.com", "Ivin1234");
        Assert.assertEquals(account.getHeading(), "MY ACCOUNT", "Account heading should match");
    }

    @Test
    public void createCustomerAccountPromptDriven() {
        driver.get("https://www.automationpractice.pl");
        HomePage home = new HomePage(driver, wait, healer);
        SignInPage signIn = home.clickSignIn();

        String uniqueEmail = "khan1234+" + System.currentTimeMillis() + "@gmail.com";
        CreateAccountPage create = signIn.startCreateAccount(uniqueEmail)
                .assertFormHeading()
                .fillPersonalInfo("Arman", "Rahman", "StrongPass123", "10", "4", "2001");
        MyAccountPage account = create.submit();
        Assert.assertEquals(account.getHeading(), "MY ACCOUNT", " Your account has been created");
    }
}





