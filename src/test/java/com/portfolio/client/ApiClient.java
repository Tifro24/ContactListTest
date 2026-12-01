package com.portfolio.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiClient {

    private final HttpClient client = HttpClient.newHttpClient();
    private static final String BASE_URL = "https://thinking-tester-contact-list.herokuapp.com/";
    private final ObjectMapper mapper;

    public ApiClient(){
        mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public HttpResponse<String> post(
            String endpoint,
            Object requestBody,
            String token
    ) throws IOException, InterruptedException {
        String targetUrl = BASE_URL + endpoint;
        String jsonPayload = mapper.writeValueAsString(requestBody);
        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(targetUrl))
                .header("Content-Type", "application/json");
        if(token != null && !token.isBlank()){
            builder.header("Authorization", "Bearer " + token);
        }

        HttpRequest request = builder
                .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                .build();

        return client.send(request, HttpResponse.BodyHandlers.ofString());

    }

    public HttpResponse<String> get(
            String endpoint,
            String token
    ) throws IOException, InterruptedException {
        String targetUrl = BASE_URL + endpoint;
        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(targetUrl));
        if(token != null && !token.isBlank()){
            builder.header("Authorization", "Bearer " + token);
        }

        HttpRequest request = builder.GET().build();

        return client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    public HttpResponse<String> delete(
            String endpoint,
            String token
    ) throws IOException, InterruptedException {
            String targetUrl = BASE_URL + endpoint;
            HttpRequest.Builder builder = HttpRequest.newBuilder()
                    .uri(URI.create(targetUrl));

            if(token != null && !token.isBlank()){
                builder.header("Authorization", "Bearer " + token);
            }

            HttpRequest request = builder.DELETE().build();

            return client.send(request, HttpResponse.BodyHandlers.ofString());

    }
}
