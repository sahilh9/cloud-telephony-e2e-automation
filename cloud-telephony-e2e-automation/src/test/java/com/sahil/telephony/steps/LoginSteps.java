package com.sahil.telephony.steps;

import com.sahil.telephony.pages.DashboardPage;
import com.sahil.telephony.pages.LoginPage;
import com.sahil.telephony.utils.ConfigReader;
import com.sahil.telephony.utils.ExcelDataReader;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class LoginSteps {

    private final LoginPage loginPage = new LoginPage();
    private final DashboardPage dashboardPage = new DashboardPage();

    @Given("the telephony admin portal is open")
    public void openPortal() {
        loginPage.open(ConfigReader.get("base.ui.url"));
    }

    @When("the user logs in with username {string} and password {string}")
    public void login(String username, String password) {
        loginPage.enterUsername(username).enterPassword(password).submit();
    }

    @Then("the messaging dashboard should be visible")
    public void verifyDashboard() {
        Assert.assertTrue(dashboardPage.isLoaded(), "Dashboard did not load");
        Assert.assertEquals(dashboardPage.getTitle(), "Products");
    }

    @Then("an authentication error should be displayed")
    public void verifyAuthError() {
        Assert.assertTrue(loginPage.getErrorMessage().contains("do not match"),
                "Expected invalid credential message");
    }

    @When("campaign credentials are loaded from Excel")
    public void loadCampaignData(DataTable table) {
        List<String[]> rows = ExcelDataReader.readSheet("testdata/campaigns.xlsx", "Campaigns");
        Assert.assertFalse(rows.isEmpty(), "Campaign data sheet is empty");
        Map<String, String> example = table.asMaps().get(0);
        String username = example.get("username");
        String password = example.get("password");
        for (String[] row : rows) {
            if (row[0].equals(username)) {
                loginPage.enterUsername(row[0]).enterPassword(row[1]).submit();
                return;
            }
        }
        throw new IllegalArgumentException("No matching campaign credentials for " + username);
    }
}
