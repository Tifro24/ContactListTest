package com.portfolio.ui;

import lombok.Getter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

@Getter
public class BrowserContext {

    private WebDriver driver;

    public void startBrowser() {
        ChromeOptions options = new ChromeOptions();

        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        if (headless) {
            options.addArguments("headless");
            options.addArguments("window-size=1920,1080");


        }

        driver = new ChromeDriver(options);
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
