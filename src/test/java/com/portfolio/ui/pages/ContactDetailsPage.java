package com.portfolio.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ContactDetailsPage {

    private final WebDriverWait wait;
    private final By contactDetailsHeader = By.xpath("//h1[contains(text(), 'Contact Details')]");
    private final By firstNameField = By.id("firstName");
    private final By lastNameField = By.id("lastName");
    private final By emailField = By.id("email");
    private final By deleteButton = By.id("delete");

    public ContactDetailsPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public String getContactDetailsHeader(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(contactDetailsHeader)).getText();
    }

    public String getFirstName(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField)).getText();
    }

    public String getLastName(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameField)).getText();
    }

    public String getEmail(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).getText();
    }

    public void clickDeleteButton(){
        wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();
    }

    public String getDeleteConfirmationMessage(){
        return wait.until(ExpectedConditions.alertIsPresent()).getText();
    }

    public void acceptAlert(){
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }
}
