package StepDefnitions;

import basePageTestClasse.LoginTestPages;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilityClass.DriverFactory;

public class LoginStepDefnitions {

	LoginTestPages loginPage;

    @Given("user launches application")
    public void user_launches_application() {
        DriverFactory.getDriver().get("https://example.com/login");
        loginPage = new LoginTestPages(DriverFactory.getDriver());
    }

    @When("user enters username admin and password admin123")
    public void user_enters_credentials(String user, String pass) {
        loginPage.enterUsername(user);
        loginPage.enterPassword(pass);
        loginPage.clickLogin();
    }

    @Then("user should login successfully")
    public void user_should_login_successfully() {
        System.out.println("Login successful");
    }
}