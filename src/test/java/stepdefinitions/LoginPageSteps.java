package stepdefinitions;


import com.pages.LoginPage;
import com.qa.factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class LoginPageSteps {

    private static String actualTitle;
    private LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

    @Given("User is on login page")
    public void user_is_on_login_page() {
        DriverFactory.getDriver().get("url");
    }
//    @When("user gets the title of the page")
//    public void user_gets_the_title_of_the_page() {
//        // Write code here that turns the phrase above into concrete actions
//        throw new io.cucumber.java.PendingException();
//    }
//    @Then("page title should be {string}")
//    public void page_title_should_be(String string) {
//        // Write code here that turns the phrase above into concrete actions
//        throw new io.cucumber.java.PendingException();
//    }
    @When("user enters username {string}")
    public void user_enters_username(String string) {
        loginPage.enterUsername(string);
    }
    @When("user enters password {string}")
    public void user_enters_password(String string) {
       loginPage.enterPassword(string);
    }
    @When("user clicks on login button")
    public void user_clicks_on_login_button() {
        loginPage.clickOnLogin();
    }
    @Then("user gets the title of the page")
    public void user_gets_the_title_of_the_page() {
        actualTitle = loginPage.getLoginPageTitle();
        System.out.println("Login page title is : "+actualTitle);
    }
    @Then("page title should be {string}")
    public void page_title_should_be(String expectedTitle) {
        Assert.assertEquals(actualTitle,expectedTitle);
    }
    @Then("forgot your password link should be displayed")
    public void forgot_your_password_link_should_be_displayed() {
        Assert.assertTrue(loginPage.isForgotPasswordLinkExists());
    }

}
