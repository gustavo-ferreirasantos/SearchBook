package org.demo.application;
import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class SearchBook {

    private static final String API_KEY = "&key=AIzaSyAxAd0Th-XjV-oHoIviSvhOYIozCkLs-Ko";

    public Book searchBook(String Book){

        URI endereco = URI.create("https://www.googleapis.com/books/v1/volumes?q="+Book+API_KEY);
        System.out.println(endereco);
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(endereco).build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), Book.class);
        } catch (Exception e) {
            throw new RuntimeException("Finalizando o programa por IO ou Interrupted");
        }


    }
}