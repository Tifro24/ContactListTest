package com.portfolio.stepdefinitions;

import com.portfolio.ui.BrowserContext;
import com.portfolio.ui.pages.AddContactPage;
import com.portfolio.ui.pages.ContactListPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ContactUiStepDefinitions {

    private final BrowserContext browserContext;

    private AddContactPage addContactPage;
    private ContactListPage contactListPage;
    private String contactFirstName;
    private String contactLastName;
    private String contactEmail;

    public ContactUiStepDefinitions(
            BrowserContext browserContext) {
        this.browserContext = browserContext;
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
        contactEmail = "john316@bible.com";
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
}
