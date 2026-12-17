package com.portfolio.ui;

import lombok.Getter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

@Getter
public class BrowserContext {

    private WebDriver driver;

    public void startBrowser() {
        driver = new ChromeDriver();
    }

    public void closeBrowser(){
        if(driver != null){
            try {
                driver.quit();
            } finally {
                driver = null;
            }
        }

    }

}
