/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique;

import jakarta.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author danielson
 */
@XmlRootElement(name = "client")
public class Client extends Personne {

    private static final long serialVersionUID = 1L;

    public Client() {
        super();
    }

    @Override
    public String toString() {
        return "Client{" + "id=" + id + ", nom='" + nom + '\'' + ", prenom='"
                + prenom + '\'' + '}';
    }

}