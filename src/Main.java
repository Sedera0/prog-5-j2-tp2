import entity.*;
import controller.LocationController;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== APPLICATION DE LOCATION ===\n");

        LocationController controller = new LocationController();

        var voiture = new Voiture("V1", "Peugeot", 50.0);
        var maison = new Maison("M1", "Paris", 800.0);

        controller.getService().getManager().ajouterItem(voiture);
        controller.getService().getManager().ajouterItem(maison);

        System.out.println("=== AFFICHAGE ITEMS ===");
        controller.afficherItem("V1");
        controller.afficherItem("M1");
        controller.afficherItem("INEXISTANT");

        System.out.println("\n=== TENTATIVES DE LOCATION ===");
        controller.louerItem("V1");
        controller.louerItem("V1");
        controller.louerItem("M1");

        System.out.println("\n=== STATUT FINAL ===");
        controller.afficherItem("V1");
        controller.afficherItem("M1");
    }
}