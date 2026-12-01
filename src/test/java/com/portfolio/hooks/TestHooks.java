package com.portfolio.hooks;

import com.portfolio.client.ApiClient;
import com.portfolio.context.ScenarioContext;
import io.cucumber.java.After;
import org.junit.jupiter.api.Assertions;

import java.io.IOException;
import java.net.http.HttpResponse;

public class TestHooks {
    private final ScenarioContext context;
    private final ApiClient apiClient;

    public TestHooks(ScenarioContext context, ApiClient apiClient){
        this.context = context;
        this.apiClient = apiClient;
    }
    HttpResponse<String> response;

    @After("@registration or @contacts")
    public void deleteUser() throws IOException, InterruptedException {
        if(context.getAuthenticationToken() != null && !context.getAuthenticationToken().isBlank()) {
            response = apiClient.delete("users/me", context.getAuthenticationToken());
            Assertions.assertEquals(200, response.statusCode(), "Test clean up failed");
        }
    }
}
