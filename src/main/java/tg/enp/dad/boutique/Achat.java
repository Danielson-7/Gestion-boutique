/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author dathub
 */
@XmlRootElement
public class Achat implements Serializable {

    private static final long serialVersionUID = 1L;
    private long id;
    private LocalDate dateAchat;
    private double remise;
    private Employe employe;
    private Client client;
    private List<ProduitAchete> listePa = new ArrayList<>();

    public Achat() {
    }

    public Achat(long id, LocalDate dateAchat, double remise, Employe employe, Client client, List<ProduitAchete> listePa) {
        this.id = id;
        this.dateAchat = dateAchat;
        this.remise = remise;
        this.employe = employe;
        this.client = client;
        this.listePa = listePa;
    }

    public double getRemiseTotale() {
        double totalRemise = this.remise;
        if (listePa != null) {
            for (ProduitAchete pa : listePa) {
                if (pa != null) {
                    totalRemise += pa.getRemise();
                }
            }
        }
        return totalRemise;
    }

    public double getTotalPayer() {
        double total = 0.0;
        if (listePa != null) {
            for (ProduitAchete pa : listePa) {
                if (pa != null && pa.getProduit() != null) {
                    total += pa.getProduit().getPrixUnitaire();
                }
            }
        }
        return total - this.getRemiseTotale();
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public LocalDate getDateAchat() {
        return dateAchat;
    }

    public void setDateAchat(LocalDate dateAchat) {
        this.dateAchat = dateAchat;
    }

    public double getRemise() {
        return remise;
    }

    public void setRemise(double remise) {
        this.remise = remise;
    }

    public Employe getEmploye() {
        return employe;
    }

    public void setEmploye(Employe employe) {
        this.employe = employe;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    @XmlTransient
    public List<ProduitAchete> getProduitsAchetes() {
        return this.listePa;
    }

    public void setProduitsAchetes(List<ProduitAchete> produitsAchetes) {
        this.listePa = produitsAchetes;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Achat achat = (Achat) obj;
        return this.id == achat.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    @Override
    public String toString() {
        return "Achat{" + "id=" + id + ", dateAchat=" + dateAchat + ", remise="
                + remise + ", employe=" + employe + ", client=" + client
                + ", produitsAchetes=" + listePa + '}';
    }

}
