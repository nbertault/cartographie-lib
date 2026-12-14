package fr.cours.info.tp.ferroviaire.cartographie.models;

/**
 * Représente une gare du réseau ferroviaire.
 *
 * <p>Une gare porte un nom et dispose d'un nombre de quais sur lesquels les
 * trains peuvent s'arrêter.</p>
 */
public class Gare {
    private String nom;
    private int nombreQuais;

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getNombreQuais() {
        return nombreQuais;
    }

    public void setNombreQuais(int nombreQuais) {
        this.nombreQuais = nombreQuais;
    }
}
