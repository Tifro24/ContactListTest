package com.portfolio.stepdefinitions;

import com.portfolio.context.ScenarioContext;
import com.portfolio.models.CreateContactRequest;
import com.portfolio.models.CreateUserRequest;
import com.portfolio.steplibrary.ContactStepLibrary;
import com.portfolio.steplibrary.RegistrationStepLibrary;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;

public class SecurityStepDefinitions {
    private final ContactStepLibrary contactStepLibrary;
    private final RegistrationStepLibrary registrationStepLibrary;
    private final ScenarioContext scenarioContext;

    public SecurityStepDefinitions(ContactStepLibrary contactStepLibrary,
                                   RegistrationStepLibrary registrationStepLibrary,
                                   ScenarioContext scenarioContext){
        this.contactStepLibrary = contactStepLibrary;
        this.registrationStepLibrary = registrationStepLibrary;
        this.scenarioContext = scenarioContext;
    }

    CreateUserRequest createUserRequest;
    CreateContactRequest createContactRequest;

    @When("I retrieve all contacts without an authentication token")
    public void iRetrieveAllContactsWithoutAnAuthenticationToken() throws IOException, InterruptedException {
        contactStepLibrary.getAllContactsRequest(null);
    }

    @When("I retrieve all contacts with an invalid token")
    public void iRetrieveAllContactsWithAnInvalidToken() throws IOException, InterruptedException {
        contactStepLibrary.getAllContactsRequest("invalid356");
    }

    @Then("the returned response status code should be {int}")
    public void validateStatusCode(int expectedStatusCode) {
        contactStepLibrary.validateStatusCode(expectedStatusCode);
    }

    @Given("two independently registered users exist")
    public void twoIndependentlyRegisteredUsersExist() throws IOException, InterruptedException {
        createUserRequest = registrationStepLibrary.createUserRequest("Dom", "A");
        registrationStepLibrary.postCreateUserRequest(createUserRequest);
        registrationStepLibrary.validateStatusCode(201);
        registrationStepLibrary.validateReturnedToken(true);
        scenarioContext.storeUserToken("userA", registrationStepLibrary.extractToken());
        createUserRequest = registrationStepLibrary.createUserRequest("Dom", "B");
        registrationStepLibrary.postCreateUserRequest(createUserRequest);
        registrationStepLibrary.validateStatusCode(201);
        registrationStepLibrary.validateReturnedToken(true);
        scenarioContext.storeUserToken("userB", registrationStepLibrary.extractToken());

    }

    @And("User A has created a contact")
    public void userAHasCreatedAContact() throws IOException, InterruptedException {
        createContactRequest = contactStepLibrary.createContactRequest("Barcola", "Sylvester");
        contactStepLibrary.postCreateContactRequest(createContactRequest, scenarioContext.getUserToken("userA"));
        contactStepLibrary.validateStatusCode(201);
        scenarioContext.setContactId(contactStepLibrary.extractCreatedContactId());
    }

    @When("User B attempts to retrieve User A's contact")
    public void userBAttemptsToRetrieveUserASContact() throws IOException, InterruptedException {
        contactStepLibrary.getContactRequest(scenarioContext.getContactId(), scenarioContext.getUserToken("userB"));
    }

    @Then("access to the contact should be denied")
    public void accessToTheContactShouldBeDenied() {
        contactStepLibrary.validateStatusCode(404);
    }

    @And("User A should still be able to retrieve their contact")
    public void userAShouldStillBeAbleToRetrieveTheirContact() throws IOException, InterruptedException {
        contactStepLibrary.getContactRequest(scenarioContext.getContactId(), scenarioContext.getUserToken("userA"));
        contactStepLibrary.validateStatusCode(200);
    }
}
