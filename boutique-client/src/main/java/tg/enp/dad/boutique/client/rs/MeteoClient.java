/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package tg.enp.dad.boutique.client.rs;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 *
 * @author dathub
 */
public class MeteoClient {

    // Coordonnées de Lomé par défaut (modifiables selon besoin)
    private static final String URL =
            "https://api.open-meteo.com/v1/forecast?latitude=6.1375&longitude=1.2123&current=temperature_2m,weather_code";

    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    public String recupererMeteoBrute() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL))
                .timeout(Duration.ofSeconds(5))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            throw new RuntimeException("Erreur météo (HTTP " + response.statusCode() + ")");
        }
        return response.body();
    }
}
