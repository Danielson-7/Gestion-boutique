/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author danielson
 */
@XmlRootElement(name = "produitAchete")
public class ProduitAchete implements Serializable {

    private static final long serialVersionUID = 1L;
    private double remise;
    private Produit produit;
    private Achat achat;

    public ProduitAchete() {
    }

    public ProduitAchete(double remise, Produit produit, Achat achat) {
        this.remise = remise;
        this.produit = produit;
        this.achat = achat;
    }

    public double getRemise() {
        return remise;
    }

    public void setRemise(double remise) {
        this.remise = remise;
    }

    public Produit getProduit() {
        return produit;
    }

    public void setProduit(Produit produit) {
        this.produit = produit;
    }

   
    public Achat getAchat() {
        return achat;
    }

    public void setAchat(Achat achat) {
        this.achat = achat;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ProduitAchete pa = (ProduitAchete) obj;
        return Objects.equals(produit, pa.produit) && Objects.equals(achat, pa.achat);
    }

    @Override
    public int hashCode() {
        return Objects.hash(produit, achat);
    }

    @Override
    public String toString() {
        return "ProduitAchete{" + "remise=" + remise + ", produit="
                + produit + '}';
    }

}
