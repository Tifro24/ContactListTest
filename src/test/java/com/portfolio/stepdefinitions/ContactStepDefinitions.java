package com.portfolio.stepdefinitions;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.portfolio.context.ScenarioContext;
import com.portfolio.models.*;
import com.portfolio.steplibrary.ContactStepLibrary;
import com.portfolio.steplibrary.RegistrationStepLibrary;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ContactStepDefinitions {
    private final ScenarioContext scenarioContext;
    private final ContactStepLibrary contactStepLibrary;
    private final RegistrationStepLibrary registrationStepLibrary;
    private CreateContactRequest createContactRequest;
    private HttpResponse<String> getAllContactsResponse;
    private HttpResponse<String> postCreateContactResponse;
    private HttpResponse<String> postCreateUserResponse;

    public ContactStepDefinitions(ContactStepLibrary contactStepLibrary,
                                  ScenarioContext scenarioContext,
                                  RegistrationStepLibrary registrationStepLibrary) {
        this.contactStepLibrary = contactStepLibrary;
        this.scenarioContext = scenarioContext;
        this.registrationStepLibrary = registrationStepLibrary;
    }

    @Given("a registered user exists and is logged in")
    public void aRegisteredUserExistsAndIsLoggedIn() throws IOException, InterruptedException {
        CreateUserRequest createUserRequest = registrationStepLibrary.createUserRequest("John", "Doe");
        postCreateUserResponse = registrationStepLibrary.postCreateUserRequest(createUserRequest);
        scenarioContext.setEmail(createUserRequest.getEmail());
        scenarioContext.setPassword(createUserRequest.getPassword());
        scenarioContext.setAuthenticationToken(registrationStepLibrary.extractToken(postCreateUserResponse));
        UserLoginRequest userLoginRequest = registrationStepLibrary.createUserLoginRequest(createUserRequest.getEmail(), createUserRequest.getPassword(), false);
        postCreateUserResponse = registrationStepLibrary.postUserLoginRequest(userLoginRequest);
    }

    @Given("I create a new contact")
    public void iCreateANewContact() throws IOException, InterruptedException {
        createContactRequest = contactStepLibrary.createContactRequest("Bikembe", "Bongomo");
        postCreateContactResponse = contactStepLibrary.postCreateContactRequest(createContactRequest, scenarioContext.getSessionToken());
    }

    @When("I create a new contact with missing {string}")
    public void iCreateANewContactWithMissingField(String field) throws IOException, InterruptedException {
        if (field.equalsIgnoreCase("lastName")){
            createContactRequest = contactStepLibrary.createContactRequest("Bikembe", "");
        } else{
            createContactRequest = contactStepLibrary.createContactRequest("", "Bongomo");
        }
        contactStepLibrary.postCreateContactRequest(createContactRequest, scenarioContext.getSessionToken());
    }


    @And("the returned contact details should match the submitted details")
    public void theReturnedContactDetailsShouldMatchTheSubmittedDetails() throws JsonProcessingException {
        contactStepLibrary.validateCreatedContactResponse(createContactRequest, postCreateContactResponse);
    }

    @When("I retrieve contact details")
    public void iRetrieveContactDetails() throws IOException, InterruptedException {
        contactStepLibrary.getContactRequest(scenarioContext.getContactId(), scenarioContext.getSessionToken());
    }

    @Then("I store the session token")
    public void iStoreTheSessionToken() throws JsonProcessingException {
        scenarioContext.setSessionToken(registrationStepLibrary.extractToken(postCreateUserResponse));
    }

    @Then("I store the contact id")
    public void iStoreTheContactId() throws JsonProcessingException {
        scenarioContext.setContactId(contactStepLibrary.extractCreatedContactId(postCreateContactResponse));
    }

    @When("I retrieve all contact details")
    public void iRetrieveAllContactDetails() throws IOException, InterruptedException {
        getAllContactsResponse = contactStepLibrary.getAllContactsRequest(scenarioContext.getSessionToken());
    }

    @Then("the invalid contact has not been created")
    public void theInvalidContactHasNotBeenCreated() throws JsonProcessingException {
        contactStepLibrary.validateContactListIsEmpty(getAllContactsResponse);
    }

    @And("an existing contact belongs to the user")
    public void anExistingContactBelongsToTheUser() throws IOException, InterruptedException {
        createContactRequest = contactStepLibrary.createContactRequest("Bikembe", "Bongomo");
        postCreateContactResponse = contactStepLibrary.postCreateContactRequest(createContactRequest, scenarioContext.getSessionToken());
        assertEquals(201, postCreateContactResponse.statusCode());
        scenarioContext.setContactId(contactStepLibrary.extractCreatedContactId(postCreateContactResponse));
    }

    @When("I delete the existing contact")
    public void iDeleteTheExistingContact() throws IOException, InterruptedException {
        scenarioContext.setLatestResponse(contactStepLibrary.deleteContactRequest());
    }
}
