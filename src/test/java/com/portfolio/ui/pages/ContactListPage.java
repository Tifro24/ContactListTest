package com.portfolio.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ContactListPage {

    private final WebDriverWait wait;
    private final By addContactsButton = By.id("add-contact");
    private final By logoutButton = By.id("logout");
    private final By contactListHeader = By.xpath("//h1[contains(text(),'Contact List')]");

    public ContactListPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public boolean isAddContactsButtonDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(addContactsButton)).isDisplayed();
    }

    public boolean isLogoutButtonDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logoutButton)).isDisplayed();
    }

    public boolean isContactListHeaderDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(contactListHeader)).isDisplayed();
    }
}
