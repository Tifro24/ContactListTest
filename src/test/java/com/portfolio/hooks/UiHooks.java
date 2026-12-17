package com.portfolio.hooks;

import com.portfolio.ui.BrowserContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class UiHooks {

    private final BrowserContext browserContext;

    public UiHooks(BrowserContext browserContext){
        this.browserContext = browserContext;
    }

    @Before("@ui")
    public void setUpBrowser(){
        browserContext.startBrowser();
    }

    @After("@ui")
    public void tearDownBrowser(){
        browserContext.closeBrowser();
    }
}
