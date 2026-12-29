package com.portfolio.stepdefinitions;

import com.portfolio.context.ScenarioContext;
import com.portfolio.models.CreateContactRequest;
import com.portfolio.steplibrary.ContactStepLibrary;
import com.portfolio.ui.BrowserContext;
import com.portfolio.ui.pages.AddContactPage;
import com.portfolio.ui.pages.ContactDetailsPage;
import com.portfolio.ui.pages.ContactListPage;
import com.portfolio.utils.RegistrationUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.*;

public class ContactUiStepDefinitions {

    private final BrowserContext browserContext;
    private final ContactStepLibrary contactStepLibrary;
    private final ScenarioContext scenarioContext;
    private final RegistrationUtils registrationUtils;

    private AddContactPage addContactPage;
    private ContactListPage contactListPage;
    private ContactDetailsPage contactDetailsPage;
    private String contactFirstName;
    private String contactLastName;
    private String contactEmail;

    public ContactUiStepDefinitions(
            BrowserContext browserContext,
            ContactStepLibrary contactStepLibrary,
            ScenarioContext scenarioContext,
            RegistrationUtils registrationUtils) {
        this.browserContext = browserContext;
        this.contactStepLibrary = contactStepLibrary;
        this.scenarioContext = scenarioContext;
        this.registrationUtils = registrationUtils;
    }

    @And("I open the Add Contacts page")
    public void iNavigateToTheAddContactsPage() {
        contactListPage = new ContactListPage(browserContext.getDriver());
        contactListPage.clickAddContactsButton();
        addContactPage = new AddContactPage(browserContext.getDriver());

        assertTrue(addContactPage.isFirstNameFieldDisplayed(),
                "First Name field should be visible on the add contact page");

        assertTrue(addContactPage.isLastNameFieldDisplayed(),
                "Last Name field should be visible on the add contact page");

        assertEquals("Add Contact", addContactPage.getAddContactHeader(),
                "Add Contact header should be visible on the add contact page");
    }

    @And("I enter valid contact details")
    public void iEnterValidContactDetails() {
        contactFirstName = "Patrice";
        contactLastName = "Lumumba";
        contactEmail = registrationUtils.createRandomEmail();
        addContactPage.enterFirstName(contactFirstName);
        addContactPage.enterLastName(contactLastName);
        addContactPage.enterEmail(contactEmail);
    }

    @When("I submit the new contact")
    public void iSubmitTheNewContact() {
        addContactPage.clickSubmitButton();
    }

    @Then("the new contact should appear on the Contacts List")
    public void theNewContactShouldAppearOnTheContactsList() {
        assertEquals(1, contactListPage.countMatchingContacts(
                contactFirstName,
                contactLastName,
                contactEmail
        ), "Exactly one matching contact should exist");
    }

    @And("a contact has been created via the API")
    public void iCreateANewContact() throws IOException, InterruptedException {
        CreateContactRequest createContactRequest = contactStepLibrary.createContactRequest("Bikembe", "Bongomo");
        HttpResponse<String> postCreateContactResponse = contactStepLibrary.postCreateContactRequest(createContactRequest, scenarioContext.getAuthenticationToken());
        assertEquals(201, postCreateContactResponse.statusCode(), "Create contact failed");
        scenarioContext.setContactId(contactStepLibrary.extractCreatedContactId(postCreateContactResponse));
        contactFirstName = createContactRequest.getFirstName();
        contactLastName = createContactRequest.getLastName();
        contactEmail = createContactRequest.getEmail();
    }

    @And("I open the existing contact")
    public void iOpenTheExistingContact() {
        contactListPage = new ContactListPage(browserContext.getDriver());
        contactListPage.openContact(contactFirstName, contactLastName, contactEmail);
    }

    @And("I validate the contact details for the created contact")
    public void iValidateTheContactDetailsForTheCreatedContact() {
        contactDetailsPage = new ContactDetailsPage(browserContext.getDriver());

        assertEquals("Contact Details", contactDetailsPage.getContactDetailsHeader(),
                "Contact Details header should be visible on the add contact page");

        assertEquals(contactFirstName, contactDetailsPage.getFirstName(),
                "The first name value should match the created contact first name");

        assertEquals(contactLastName, contactDetailsPage.getLastName(),
                "The last name value should match the created contact last name");

        assertEquals(contactEmail, contactDetailsPage.getEmail(),
                "The email value should match the created contact email");
    }


    @And("I delete the contact through the UI")
    public void iDeleteTheContactThroughTheUI() {
        contactDetailsPage.clickDeleteButton();
        assertEquals("Are you sure you want to delete this contact?",
                contactDetailsPage.getDeleteConfirmationMessage());
        contactDetailsPage.acceptAlert();
    }

    @Then("the deleted contact should no longer appear in the Contact List")
    public void theDeletedContactShouldNoLongerAppearInTheContactList() throws IOException, InterruptedException {
        assertTrue(contactListPage.isContactListHeaderDisplayed(),
                "Contact List header should be visible on the contact list page");
        assertTrue(contactListPage.isContactAbsent(contactFirstName, contactLastName, contactEmail));
        scenarioContext.setLatestResponse(contactStepLibrary.getContactRequest(scenarioContext.getContactId(), scenarioContext.getAuthenticationToken()));
        assertEquals(404, scenarioContext.getLatestResponse().statusCode());

    }
}
