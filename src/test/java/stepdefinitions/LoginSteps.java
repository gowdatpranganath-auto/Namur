package stepdefinitions;

import base.BaseTest;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.DashboardPage;
import pages.LoginPage;

public class LoginSteps {

    LoginPage loginPage;
    DashboardPage dashboardPage;

    @Given("User launches the app")
    public void launchApp() {
        // handled by BaseTest @Before
        loginPage = new LoginPage(BaseTest.driver, BaseTest.wait);
        dashboardPage = new DashboardPage(BaseTest.driver, BaseTest.wait);
    }

    @When("User accepts permission if prompted")
    public void acceptPermission() {
        loginPage.acceptPermissionIfPresent();
    }

    @And("User clicks Google sign in")
    public void clickGoogleSignIn() {
        loginPage.clickGoogleSignIn();
    }

    @Then("User should see the dashboard")
    public void verifyDashboard() {
        Assert.assertTrue(dashboardPage.isDashboardLoaded());
    }
}