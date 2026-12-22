package com.portfolio.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddContactPage {

    private final WebDriverWait wait;
    private final By addContactHeader = By.xpath("//h1[contains(text(), 'Add Contact')]");
    private final By firstNameField = By.id("firstName");
    private final By lastNameField = By.id("lastName");
    private final By emailField = By.id("email");
    private final By submitButton = By.id("submit");

    public AddContactPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public String getAddContactHeader(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(addContactHeader)).getText();
    }

    public boolean isFirstNameFieldDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField)).isDisplayed();
    }

    public boolean isLastNameFieldDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameField)).isDisplayed();
    }


    public void clickSubmitButton(){
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
    }

    public void enterFirstName(String firstName){
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField)).sendKeys(firstName);
    }

    public void enterLastName(String lastName){
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameField)).sendKeys(lastName);
    }

    public void enterEmail(String email){
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
    }

}
