package entity;

public class Voiture implements Locationable {
    private String id;
    private String marque;
    private double prixJour;
    private boolean disponible = true;

    public Voiture(String id, String marque, double prixJour) {
        this.id = id;
        this.marque = marque;
        this.prixJour = prixJour;
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return "Voiture " + marque;
    }

    public double getPrix() {
        return prixJour;
    }

    public boolean estDisponible() {
        return disponible;
    }

    public void setDisponible(boolean dispo) {
        this.disponible = dispo;
    }
}