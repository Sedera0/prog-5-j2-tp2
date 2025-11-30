package entity;

public class Personnel implements Locationneur {
    private String id;
    private String nom;
    private String prenom;

    public Personnel(String id, String nom, String prenom) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
    }

    @Override
    public String getIdentifiant() {
        return id;
    }

    @Override
    public String getNom() {
        return prenom + " " + nom;
    }

    @Override
    public String getType() {
        return "Personnel";
    }
}