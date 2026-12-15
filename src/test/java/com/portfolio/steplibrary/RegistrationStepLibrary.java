package com.portfolio.steplibrary;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.portfolio.client.ApiClient;
import com.portfolio.context.ScenarioContext;
import com.portfolio.models.CreateUserRequest;
import com.portfolio.models.CreateUserResponse;
import com.portfolio.models.UserLoginRequest;
import com.portfolio.utils.RegistrationUtils;


import java.io.IOException;
import java.net.http.HttpResponse;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.junit.jupiter.api.Assertions.*;

public class RegistrationStepLibrary {
    private final RegistrationUtils registrationUtils;
    private final ApiClient apiClient;
    private final ScenarioContext scenarioContext;
    private final ObjectMapper mapper;

    public RegistrationStepLibrary(
            RegistrationUtils registrationUtils,
            ApiClient apiClient,
            ScenarioContext scenarioContext) {

        this.registrationUtils = registrationUtils;
        this.apiClient = apiClient;
        this.scenarioContext = scenarioContext;
        this.mapper = new ObjectMapper();
        this.mapper.registerModule(new JavaTimeModule());
        this.mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public CreateUserRequest createUserRequest(String firstName, String lastName){
        return CreateUserRequest.builder().
                firstName(firstName)
                .lastName(lastName)
                .email(randomEmail())
                .password("validPassword")
                .build();

    }

    public HttpResponse<String> postCreateUserRequest(CreateUserRequest createdUser) throws IOException, InterruptedException {
        HttpResponse<String> response = apiClient.post("users", createdUser, null);
        scenarioContext.setLatestResponse(response);
        return response;
    }

    public void validateCreatedUserResponse(String firstName, String lastName, String email, HttpResponse<String> createUserResponse) throws JsonProcessingException {
        CreateUserResponse actualResponse = mapper.readValue(createUserResponse.body(), CreateUserResponse.class);

        assertEquals(firstName, actualResponse.getUser().getFirstName());
        assertEquals(lastName, actualResponse.getUser().getLastName());
        assertEquals(email, actualResponse.getUser().getEmail());
    }

    public void validateReturnedToken(boolean expectToken, HttpResponse<String> createUserResponse) throws JsonProcessingException {
        String responseBody = createUserResponse.body();
        if(responseBody == null || responseBody.isBlank()){
            assertFalse(expectToken, "Expected an authentication token but the response body was empty");
            return;
        }
        JsonNode jsonResponse = mapper.readTree(responseBody);
        String actualToken = jsonResponse.path("token").asText("");
        if(expectToken){
            assertFalse(actualToken.isBlank(), "Expected a non-empty authentication token");
        }
        else{
            assertTrue(actualToken.isBlank(), "Expected an empty authentication token");
        }

    }

    public String randomEmail(){
        return registrationUtils.createRandomEmail();
    }

    public UserLoginRequest createUserLoginRequest(String email, String password, boolean invalid){
       if(invalid){
           return UserLoginRequest.builder().email(email).password("falsePassword!").build();
       }
       else{
           return UserLoginRequest.builder().email(email).password(password).build();

       }
    }

    public HttpResponse<String> postUserLoginRequest(UserLoginRequest userLoginRequest) throws IOException, InterruptedException {
        HttpResponse<String> response = apiClient.post("users/login", userLoginRequest, null);
        scenarioContext.setLatestResponse(response);
        return response;
    }

    public String extractToken(HttpResponse<String> createUserResponse) throws JsonProcessingException {
        String responseBody = createUserResponse.body();
        JsonNode jsonResponse = mapper.readTree(responseBody);
        return jsonResponse.path("token").asText("");
    }
}
