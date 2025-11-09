package com.fstt.service;

import com.fstt.entity.Carburant;
import com.fstt.entity.Station;
import com.fstt.entity.HistoCarb;
import com.fstt.repository.CarburantRepository;
import com.fstt.repository.StationRepository;
import com.fstt.repository.HistoCarbRepository;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.util.Date;
import java.util.logging.Logger;

@ApplicationScoped
@Transactional
public class DatabaseInitializer {

    private static final Logger logger = Logger.getLogger(DatabaseInitializer.class.getName());

    @Inject
    private CarburantRepository carburantRepository;

    @Inject
    private StationRepository stationRepository;

    @Inject
    private HistoCarbRepository histoCarbRepository;

    @PostConstruct
    public void initialize() {
        try {
            if (isDatabaseEmpty()) {
                logger.info("🔄 Initialisation des données...");
                loadInitialData();
                logger.info("✅ Données initiales chargées avec succès");
            } else {
                logger.info("✅ Base de données déjà peuplée");
            }
        } catch (Exception e) {
            logger.severe("❌ Erreur lors de l'initialisation des données: " + e.getMessage());
        }
    }

    private boolean isDatabaseEmpty() {
        try {
            return carburantRepository.findAll().isEmpty();
        } catch (Exception e) {
            // Si la table n'existe pas encore, on considère la base comme vide
            return true;
        }
    }

    private void loadInitialData() {
        // Créer les carburants
        Carburant sp95 = new Carburant("SP95", "Sans Plomb 95");
        Carburant sp98 = new Carburant("SP98", "Sans Plomb 98");
        Carburant gazole = new Carburant("Gazole", "Diesel");
        Carburant gpl = new Carburant("GPL", "Gaz de Pétrole Liquéfié");

        carburantRepository.save(sp95);
        carburantRepository.save(sp98);
        carburantRepository.save(gazole);
        carburantRepository.save(gpl);

        logger.info("✅ Carburants créés: SP95, SP98, Gazole, GPL");

        // Créer les stations
        Station station1 = new Station("Station Centre Ville", "123 Avenue Hassan II", "Casablanca");
        Station station2 = new Station("Station Rabat", "456 Avenue Mohammed V", "Rabat");
        Station station3 = new Station("Station Marrakech", "789 Place Jemaa el-Fna", "Marrakech");

        stationRepository.save(station1);
        stationRepository.save(station2);
        stationRepository.save(station3);

        logger.info("✅ Stations créées: Casablanca, Rabat, Marrakech");

        // Créer les prix historiques
        Date aujourdhui = new Date();

        histoCarbRepository.save(new HistoCarb(station1, sp95, new BigDecimal("15.50"), aujourdhui));
        histoCarbRepository.save(new HistoCarb(station1, sp98, new BigDecimal("16.20"), aujourdhui));
        histoCarbRepository.save(new HistoCarb(station1, gazole, new BigDecimal("14.80"), aujourdhui));

        histoCarbRepository.save(new HistoCarb(station2, sp95, new BigDecimal("15.30"), aujourdhui));
        histoCarbRepository.save(new HistoCarb(station2, sp98, new BigDecimal("16.00"), aujourdhui));
        histoCarbRepository.save(new HistoCarb(station2, gpl, new BigDecimal("8.50"), aujourdhui));

        histoCarbRepository.save(new HistoCarb(station3, sp95, new BigDecimal("15.70"), aujourdhui));
        histoCarbRepository.save(new HistoCarb(station3, gazole, new BigDecimal("14.90"), aujourdhui));

        logger.info("✅ Prix historiques créés pour toutes les stations");
    }
}