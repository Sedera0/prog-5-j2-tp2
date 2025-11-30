package controller;

import service.LocationService;
import java.util.logging.Logger;
import entity.Locationable;

public class LocationController {
    private static final Logger logger = Logger.getLogger(LocationController.class.getName());
    private LocationService service = new LocationService();

    public void afficherItem(String id) {
        logger.info("Controller: afficher " + id);
        Locationable item = service.getItem(id);
        System.out.println("✓ " + item.getNom());
        System.out.println("  Prix: " + item.getPrix() + "€");
        System.out.println("  Disponible: " + (item.estDisponible() ? "OUI" : "NON"));
    }

    public void louerItem(String id) {
        logger.info("Controller: louer " + id);
        boolean succes = service.louer(id);
        if (succes) {
            System.out.println("✓ Location réussie!");
        } else {
            System.out.println("✗ Location impossible");
        }
    }

    public LocationService getService() {
        return service;
    }
}