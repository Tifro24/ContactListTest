package com.portfolio.steplibrary;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.portfolio.client.ApiClient;
import com.portfolio.context.ScenarioContext;
import com.portfolio.models.*;
import com.portfolio.utils.RegistrationUtils;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class ContactStepLibrary {
    private final RegistrationUtils registrationUtils;
    private final ScenarioContext scenarioContext;
    private final ApiClient apiClient;

    public ContactStepLibrary(
            RegistrationUtils registrationUtils,
            ScenarioContext scenarioContext,
            ApiClient apiClient) {
        this.registrationUtils = registrationUtils;
        this.scenarioContext = scenarioContext;
        this.apiClient = apiClient;

    }

    public CreateContactRequest createContactRequest(String firstName, String lastName){
        return CreateContactRequest.builder()
                .firstName(firstName)
                .lastName(lastName)
                .birthdate(LocalDate.of(2009, 7,14))
                .email(registrationUtils.createRandomEmail())
                .phone("07548270377")
                .street1("first street")
                .street2("second street")
                .city("Big City")
                .stateProvince("Ogun State")
                .postalCode("NW2 4ED")
                .country("UK")
                .build();

    }

    public HttpResponse<String> postCreateContactRequest(CreateContactRequest createContactRequest, String sessionToken) throws IOException, InterruptedException {
       HttpResponse<String> response = apiClient.post("contacts", createContactRequest, sessionToken);
       scenarioContext.setLatestResponse(response);
       return response;
    }

    public HttpResponse<String> getContactRequest(String contactId, String sessionToken) throws IOException, InterruptedException {
        String targetEndpoint = "contacts/" + contactId;
        HttpResponse<String> response = apiClient.get(targetEndpoint, sessionToken);
        scenarioContext.setLatestResponse(response);
        return response;
    }

    public HttpResponse<String> getAllContactsRequest(String sessionToken) throws IOException, InterruptedException {
        HttpResponse<String> response = apiClient.get("contacts", sessionToken);
        scenarioContext.setLatestResponse(response);
        return response;
    }

    public HttpResponse<String> deleteContactRequest() throws IOException, InterruptedException {
        String targetEndpoint = "contacts/" + scenarioContext.getContactId();
        HttpResponse<String> response = apiClient.delete(targetEndpoint, scenarioContext.getSessionToken());
        assertEquals(200, response.statusCode());
        return response;
    }

    public void validateContactListIsEmpty(HttpResponse<String> getAllContactsResponse) throws JsonProcessingException {
        String responseBody = getAllContactsResponse.body();
        ObjectMapper mapper = new ObjectMapper();
        JsonNode contacts = mapper.readTree(responseBody);
        assertTrue(contacts.isArray());
        assertEquals(0, contacts.size());
    }

    public String extractCreatedContactId(HttpResponse<String> createContactResponse) throws JsonProcessingException {
        String responseBody = createContactResponse.body();
        ObjectMapper mapper = new ObjectMapper();
        JsonNode jsonResponse = mapper.readTree(responseBody);
        return jsonResponse.path("_id").asText("");
    }

    public void validateCreatedContactResponse(CreateContactRequest createContactRequest, HttpResponse<String> createContactResponse) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        CreateContactResponse actualResponse = mapper.readValue(createContactResponse.body(), CreateContactResponse.class);

        assertNotNull(actualResponse.get_id());
        assertEquals(createContactRequest.getFirstName(), actualResponse.getFirstName());
        assertEquals(createContactRequest.getLastName(), actualResponse.getLastName());
        assertEquals(createContactRequest.getBirthdate(), actualResponse.getBirthdate());
        assertEquals(createContactRequest.getEmail(), actualResponse.getEmail());
        assertEquals(createContactRequest.getPhone(), actualResponse.getPhone());
        assertEquals(createContactRequest.getStreet1(), actualResponse.getStreet1());
        assertEquals(createContactRequest.getStreet2(), actualResponse.getStreet2());
        assertEquals(createContactRequest.getCity(), actualResponse.getCity());
        assertEquals(createContactRequest.getStateProvince(), actualResponse.getStateProvince());
        assertEquals(createContactRequest.getPostalCode(), actualResponse.getPostalCode());
        assertEquals(createContactRequest.getCountry(), actualResponse.getCountry());

    }
}
