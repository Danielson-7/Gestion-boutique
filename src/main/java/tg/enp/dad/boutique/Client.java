/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique;

/**
 *
 * @author danielson
 */
public class Client extends Personne {

    public Client() {
        super();
    }

    @Override
    public String toString() {
        return "Client{" + "id=" + id + ", nom='" + nom + '\'' + ", prenom='"
                + prenom + '\'' + '}';
    }

}
