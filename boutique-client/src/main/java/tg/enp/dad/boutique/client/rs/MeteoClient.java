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
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author dathub
 */
public class MeteoClient {

    private static final String URL_GEO = "http://ip-api.com/json/";
    private static final Pattern CITY_PATTERN = Pattern.compile("\"city\"\\s*:\\s*\"([^\"]+)\"");
    private static final Pattern LAT_PATTERN = Pattern.compile("\"lat\"\\s*:\\s*([0-9.-]+)");
    private static final Pattern LON_PATTERN = Pattern.compile("\"lon\"\\s*:\\s*([0-9.-]+)");

    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    public String[] recupererLocalisation() {
        try {
            String geoJson = envoyerGet(URL_GEO);
            Matcher mCity = CITY_PATTERN.matcher(geoJson);
            Matcher mLat = LAT_PATTERN.matcher(geoJson);
            Matcher mLon = LON_PATTERN.matcher(geoJson);
            if (mCity.find() && mLat.find() && mLon.find()) {
                return new String[]{mCity.group(1), mLat.group(1), mLon.group(1)};
            }
        } catch (Exception e) {
        }
        return new String[]{"Lomé", "6.1375", "1.2123"};
    }

    public String recupererMeteoBrute(String lat, String lon) throws Exception {
        String url = "https://api.open-meteo.com/v1/forecast?latitude=" + lat
                + "&longitude=" + lon + "&current=temperature_2m,weather_code";
        return envoyerGet(url);
    }

    private String envoyerGet(String url) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(5))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) {
            throw new RuntimeException("Erreur HTTP " + response.statusCode());
        }
        return response.body();
    }
}
