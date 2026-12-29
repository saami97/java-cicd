package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse.BodyHandlers;
import org.junit.jupiter.api.Test;

class AppServerTest {
    @Test
    void servesGreeting() throws Exception {
        App.main(new String[0]); // needs port 8080 to be free

        var request = HttpRequest.newBuilder(URI.create("http://localhost:8080/")).build();
        var response = HttpClient.newHttpClient().send(request, BodyHandlers.ofString());

        assertEquals(200, response.statusCode());
        assertEquals("Hello from CI/CD", response.body());
    }
}