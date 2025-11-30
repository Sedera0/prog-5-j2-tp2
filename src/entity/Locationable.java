package entity;

public interface Locationable {
    String getId();

    String getNom();

    double getPrix();

    boolean estDisponible();

    void setDisponible(boolean disponible);
}