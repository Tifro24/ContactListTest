package com.portfolio.stepdefinitions;

import com.portfolio.context.ScenarioContext;
import com.portfolio.models.CreateUserRequest;
import com.portfolio.steplibrary.RegistrationStepLibrary;
import com.portfolio.ui.BrowserContext;
import com.portfolio.ui.pages.ContactListPage;
import com.portfolio.ui.pages.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.*;

public class UiStepDefinitions {

    private final BrowserContext browserContext;
    private final ScenarioContext scenarioContext;
    private final RegistrationStepLibrary registrationStepLibrary;

    private LoginPage loginPage;


    public UiStepDefinitions(BrowserContext browserContext,
                             ScenarioContext scenarioContext,
                             RegistrationStepLibrary registrationStepLibrary) {
        this.browserContext = browserContext;
        this.scenarioContext = scenarioContext;
        this.registrationStepLibrary = registrationStepLibrary;
    }

    @Given("I navigate to the Contact List login page")
    public void iNavigateToContactListLoginPage(){
        loginPage = new LoginPage(browserContext.getDriver());
        loginPage.navigateToLoginPage();
    }

    @Then("I should see the email field")
    public void iShouldSeeTheEmailField(){
        assertTrue(loginPage.isEmailFieldDisplayed(),
                "Email field should be visible on the login page");
    }

    @Then("I should see the password field")
    public void iShouldSeeThePasswordField(){
        assertTrue(loginPage.isPasswordFieldDisplayed(),
                "Password field should be visible on the login page");
    }

    @Then("I should see the submit button")
    public void iShouldSeeTheSubmitButton(){
        assertTrue(loginPage.isSubmitButtonDisplayed(),
                "Submit button should be visible on the login page");
    }

    @Given("a test user has been registered through the API")
    public void aTestUserHasBeenRegisteredThroughTheAPI() throws IOException, InterruptedException {
        CreateUserRequest createUserRequest = registrationStepLibrary.createUserRequest("John", "Doe");
        HttpResponse<String> postCreateUserResponse = registrationStepLibrary.postCreateUserRequest(createUserRequest);
        assertEquals(201, postCreateUserResponse.statusCode());
        String token = registrationStepLibrary.extractToken(postCreateUserResponse);
        assertNotNull(token, "Registration token should not be null");
        assertFalse(token.isBlank(), "Registration token should not be blank");

        scenarioContext.setAuthenticationToken(token);
        scenarioContext.setEmail(createUserRequest.getEmail());
        scenarioContext.setPassword(createUserRequest.getPassword());
    }

    @When("I log in through the UI with a {string} password")
    public void iLogInThroughTheUIWithValidCredentials(String validOrInvalid) {

        String password = switch(validOrInvalid.toLowerCase()){
            case "valid" -> scenarioContext.getPassword();
            case "invalid" -> "invalid-password";
            default -> throw new IllegalArgumentException(
                    "Unsupported password type: "  + validOrInvalid);
        };
       loginPage.enterEmail(scenarioContext.getEmail());
       loginPage.enterPassword(password);
       loginPage.clickSubmit();
    }

    @Then("I should see the Contact List page")
    public void iShouldSeeTheContactListPage() {
        ContactListPage contactListPage = new ContactListPage(browserContext.getDriver());

        assertTrue(contactListPage.isAddContactsButtonDisplayed(),
                "Add Contacts button should be visible on the contact list page");

        assertTrue(contactListPage.isLogoutButtonDisplayed(),
                "Logout button should be visible on the contact list page");

        assertTrue(contactListPage.isContactListHeaderDisplayed(),
                "Contact List header should be visible on the contact list page");
    }

    @Then("I should see a login error message")
    public void iShouldSeeALoginErrorMessage() {
        assertEquals(
                "Incorrect username or password",
                loginPage.getLoginErrorMessage(),
                "Unexpected login error message"
        );
    }
}
