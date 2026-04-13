package com.example.pharmacy;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Base64;

public class TestReorder {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        
        // 1. Register User
        String registerBody = "{\"name\":\"Test User\",\"email\":\"test@example.com\",\"password\":\"test\",\"role\":\"ROLE_USER\"}";
        HttpRequest req1 = HttpRequest.newBuilder()
            .uri(URI.create("http://localhost:8080/users/register"))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(registerBody))
            .build();
        client.send(req1, HttpResponse.BodyHandlers.ofString());

        // 2. Reorder
        String authStr = Base64.getEncoder().encodeToString("test@example.com:test".getBytes());
        HttpRequest req2 = HttpRequest.newBuilder()
            .uri(URI.create("http://localhost:8080/orders/reorder/1"))
            .header("Authorization", "Basic " + authStr)
            .POST(HttpRequest.BodyPublishers.noBody())
            .build();
        HttpResponse<String> resp2 = client.send(req2, HttpResponse.BodyHandlers.ofString());
        
        System.out.println("Status: " + resp2.statusCode());
        System.out.println("Body: " + resp2.body());
    }
}
