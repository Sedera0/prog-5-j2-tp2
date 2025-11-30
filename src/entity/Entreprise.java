package entity;

public class Entreprise implements Locationneur {
    private String siret;
    private String raisonSociale;
    private String secteur;

    public Entreprise(String siret, String raisonSociale, String secteur) {
        this.siret = siret;
        this.raisonSociale = raisonSociale;
        this.secteur = secteur;
    }

    @Override
    public String getIdentifiant() {
        return siret;
    }

    @Override
    public String getNom() {
        return raisonSociale;
    }

    @Override
    public String getType() {
        return "Entreprise (" + secteur + ")";
    }
}