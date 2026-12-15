package com.portfolio.stepdefinitions;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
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
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SecurityStepDefinitions {
    private final ContactStepLibrary contactStepLibrary;
    private final RegistrationStepLibrary registrationStepLibrary;
    private final ScenarioContext scenarioContext;
    private HttpResponse<String> getContactResponse;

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

    @Given("two independently registered users exist")
    public void twoIndependentlyRegisteredUsersExist() throws IOException, InterruptedException {
        createUserRequest = registrationStepLibrary.createUserRequest("Dom", "A");
        HttpResponse<String> postCreateUserResponse = registrationStepLibrary.postCreateUserRequest(createUserRequest);
        assertEquals(201, postCreateUserResponse.statusCode());
        registrationStepLibrary.validateReturnedToken(true, postCreateUserResponse);
        scenarioContext.storeUserToken("userA", registrationStepLibrary.extractToken(postCreateUserResponse));
        createUserRequest = registrationStepLibrary.createUserRequest("Dom", "B");
        postCreateUserResponse = registrationStepLibrary.postCreateUserRequest(createUserRequest);
        assertEquals(201, postCreateUserResponse.statusCode());
        registrationStepLibrary.validateReturnedToken(true, postCreateUserResponse);
        scenarioContext.storeUserToken("userB", registrationStepLibrary.extractToken(postCreateUserResponse));

    }

    @And("User A has created a contact")
    public void userAHasCreatedAContact() throws IOException, InterruptedException {
        createContactRequest = contactStepLibrary.createContactRequest("Barcola", "Sylvester");
        HttpResponse<String> postCreateContactResponse = contactStepLibrary.postCreateContactRequest(createContactRequest, scenarioContext.getUserToken("userA"));
        assertEquals(201, postCreateContactResponse.statusCode());
        scenarioContext.setContactId(contactStepLibrary.extractCreatedContactId(postCreateContactResponse));
    }

    @When("User B attempts to retrieve User A's contact")
    public void userBAttemptsToRetrieveUserASContact() throws IOException, InterruptedException {
        getContactResponse = contactStepLibrary.getContactRequest(scenarioContext.getContactId(), scenarioContext.getUserToken("userB"));
    }

    @Then("access to the contact should be denied")
    public void accessToTheContactShouldBeDenied() {
        assertEquals(404, getContactResponse.statusCode());
    }

    @And("User A should still be able to retrieve their contact")
    public void userAShouldStillBeAbleToRetrieveTheirContact() throws IOException, InterruptedException {
       getContactResponse = contactStepLibrary.getContactRequest(scenarioContext.getContactId(), scenarioContext.getUserToken("userA"));
       assertEquals(200, getContactResponse.statusCode());
        ObjectMapper mapper = new ObjectMapper();
       JsonNode jsonResponse = mapper.readTree(getContactResponse.body());
       assertEquals(scenarioContext.getContactId(), jsonResponse.path("_id").asText());
    }
}
