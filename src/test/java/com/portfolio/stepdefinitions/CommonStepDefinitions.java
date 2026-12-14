package com.portfolio.stepdefinitions;

import com.portfolio.context.ScenarioContext;
import io.cucumber.java.en.Then;

import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class CommonStepDefinitions {

    private final ScenarioContext scenarioContext;

    public CommonStepDefinitions (ScenarioContext scenarioContext){
        this.scenarioContext = scenarioContext;
    }

    @Then("the response status code should be {int}")
    public void validateStatusCode(int expectedStatusCode) {

        HttpResponse<String> response =
                scenarioContext.getLatestResponse();

        assertNotNull(response, "No HTTP response has been stored");

        assertEquals(expectedStatusCode, response.statusCode());
    }
}
