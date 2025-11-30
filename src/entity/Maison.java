package entity;

public class Maison implements Locationable {
    private String id;
    private String adresse;
    private double prixMois;
    private boolean disponible = true;

    public Maison(String id, String adresse, double prixMois) {
        this.id = id;
        this.adresse = adresse;
        this.prixMois = prixMois;
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return "Maison " + adresse;
    }

    public double getPrix() {
        return prixMois;
    }

    public boolean estDisponible() {
        return disponible;
    }

    public void setDisponible(boolean dispo) {
        this.disponible = dispo;
    }
}