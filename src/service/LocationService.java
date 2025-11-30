package service;

import entity.Locationable;
import manager.LocationManager;
import java.util.logging.Logger;

public class LocationService {
    private static final Logger logger = Logger.getLogger(LocationService.class.getName());
    private LocationManager manager = new LocationManager();

    public Locationable getItem(String id) {
        try {
            Locationable item = manager.trouverItem(id);
            if (item == null) {
                logger.warning("Service: Item non trouvé - " + id);
                throw new RuntimeException("Item non disponible");
            }
            return item;
        } catch (Exception e) {
            logger.severe("Erreur service: " + e.getMessage());
            throw new RuntimeException("Service indisponible");
        }
    }

    public boolean louer(String id) {
        try {
            boolean succes = manager.louerItem(id);
            if (!succes) {
                logger.warning("Échec location: " + id);
            }
            return succes;
        } catch (Exception e) {
            logger.severe("Erreur location: " + e.getMessage());
            return false;
        }
    }

    public LocationManager getManager() {
        return manager;
    }
}