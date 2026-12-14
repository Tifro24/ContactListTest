package com.portfolio.context;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

@NoArgsConstructor
@Data
public class ScenarioContext {
    private String email;
    private String password;
    private String authenticationToken;
    private String sessionToken;
    private String contactId;
    private final Map<String, String> userTokens = new HashMap<>();
    private HttpResponse<String> latestResponse;

    public void storeUserToken(String user, String token) {
        userTokens.put(user, token);
    }

    public String getUserToken(String user) {
        return userTokens.get(user);
    }
}