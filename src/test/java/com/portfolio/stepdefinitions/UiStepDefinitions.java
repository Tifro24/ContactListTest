package com.portfolio.stepdefinitions;

import com.portfolio.ui.BrowserContext;
import com.portfolio.ui.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import static org.junit.jupiter.api.Assertions.*;

public class UiStepDefinitions {

    private final BrowserContext browserContext;
    private LoginPage loginPage;

    public UiStepDefinitions(BrowserContext browserContext){
        this.browserContext = browserContext;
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
}
