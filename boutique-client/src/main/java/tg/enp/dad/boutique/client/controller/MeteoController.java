/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.client.controller;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tg.enp.dad.boutique.client.rs.MeteoClient;

/**
 *
 * @author dathub
 */
public class MeteoController {

    private final MeteoClient client = new MeteoClient();
    private static final Pattern TEMP_PATTERN = Pattern.compile("\"temperature\":([0-9.-]+)");

    public String obtenirMeteoAffichee() {
        try {
            String json = client.recupererMeteoBrute();
            Matcher matcher = TEMP_PATTERN.matcher(json);
            if (matcher.find()) {
                return "Lomé : " + matcher.group(1) + " °C";
            }
            return "Météo indisponible";
        } catch (Exception e) {
            return "Météo hors ligne";
        }
    }
}
