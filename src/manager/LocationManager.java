package manager;

import entity.Locationable;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class LocationManager {
    private static final Logger logger = Logger.getLogger(LocationManager.class.getName());
    private Map<String, Locationable> items = new HashMap<>();

    public Locationable trouverItem(String id) {
        try {
            logger.info("Recherche item: " + id);
            Locationable item = items.get(id);
            if (item == null) {
                logger.warning("Item non trouvé: " + id);
            }
            return item;
        } catch (Exception e) {
            logger.severe("Erreur recherche: " + e.getMessage());
            return null;
        }
    }

    public void ajouterItem(Locationable item) {
        items.put(item.getId(), item);
        logger.info("Item ajouté: " + item.getNom());
    }

    public boolean louerItem(String id) {
        Locationable item = trouverItem(id);
        if (item != null && item.estDisponible()) {
            item.setDisponible(false);
            logger.info("Item loué: " + item.getNom());
            return true;
        }
        return false;
    }
}