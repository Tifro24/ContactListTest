package com.portfolio.hooks;

import com.portfolio.client.ApiClient;
import com.portfolio.context.ScenarioContext;
import io.cucumber.java.After;
import org.junit.jupiter.api.Assertions;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.util.*;

public class TestHooks {
    private final ScenarioContext context;
    private final ApiClient apiClient;

    public TestHooks(ScenarioContext context, ApiClient apiClient){
        this.context = context;
        this.apiClient = apiClient;
    }

    @After("@registration or @contacts or @security or @contactManagement")
    public void deleteUser() {
        List<String> cleanUpFailures = new ArrayList<>();

        Set<String> tokens = new HashSet<>(context.getUserTokens().values());
        tokens.add(context.getAuthenticationToken());

        tokens.removeIf(token -> token == null || token.isBlank());
        int count = 0;

        for(String token : tokens){
            count++;
            try{
                HttpResponse<String> response = apiClient.delete("users/me", token);
                if(response.statusCode() != 200){
                    cleanUpFailures.add("Clean up for user: " + count + " has failed with status code: " + response.statusCode());
                }
            }

            catch (IOException e ){
                cleanUpFailures.add(
                        "Network error during cleanup: " + e.getClass().getSimpleName()
                );
            }

            catch (InterruptedException e) {
                cleanUpFailures.add("Cleanup was interrupted");
                Thread.currentThread().interrupt();
                break;
            }
        }

        Assertions.assertTrue(
                cleanUpFailures.isEmpty(),
                "Cleanup failures: " + cleanUpFailures
        );
    }
}
