/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.jadateTextea to edit this template
 */
package tg.enp.dad.boutique;

import jakarta.xml.bind.annotation.adapters.XmlAdapter;
import java.time.LocalDate;


/**
 *
 * @author dathub
 */

public class LocalDateAdapter extends XmlAdapter<String, LocalDate> {

    @Override
    public LocalDate unmarshal(String dateTexte) {
        if (dateTexte == null || dateTexte.isBlank()) {
            return null;
        }
        return LocalDate.parse(dateTexte);
    }

    @Override
    public String marshal(LocalDate date) {
        if (date == null) {
            return null;
        }
        return date.toString();
    }
}