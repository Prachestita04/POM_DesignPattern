package stepdefinitions;

import com.pages.LandingPage;
import com.pages.LoginPage;
import com.qa.factory.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

import java.util.List;
import java.util.Map;

public class LandingPageSteps {

    private LandingPage landingPage = new LandingPage(DriverFactory.getDriver());
    private LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
    private String landingPageActualTitle;

    @Given("User has already logged into the application")
    public void user_has_already_logged_into_the_application(DataTable dataTable) {
        List<Map<String,String>> credentialList = dataTable.asMaps();
        String userName = credentialList.get(0).get("userName");
        String password = credentialList.get(0).get("password");

        DriverFactory.getDriver().get("https://demowebshop.tricentis.com/");

        loginPage.doLogin(userName,password);
    }

    @Given("user is on landing page")
    public void user_is_on_landing_page() {

    }
    @When("user gets the title of the landing page")
    public void user_gets_the_title_of_the_landing_page() {
        landingPageActualTitle = landingPage.getLandingPageTitle();
        System.out.println("Landing Page title is : "+landingPageActualTitle);
    }
    @Then("page title should be {string}")
    public void page_title_should_be(String expectedLandingPageTitle) {
        Assert.assertEquals(landingPageActualTitle,expectedLandingPageTitle);
    }
    @Then("user gets different tabs")
    public void user_gets_different_tabs(DataTable expectedTabsList) {
        List<String> actualTabsList = landingPage.getTabsList();
        System.out.println("Expected tabs list is : "+expectedTabsList);
        Assert.assertTrue(expectedTabsList.asList().containsAll(actualTabsList));
    }
    @Then("landing tabs count is {int}")
    public void landing_tabs_count_is(Integer expectedTabsCount) {
        Integer actualTabsCount = landingPage.getTabsTotalCount();
        System.out.println("Number of tabs in landing page is : "+actualTabsCount);
        Assert.assertEquals(actualTabsCount,expectedTabsCount);
    }

}
