package com.fstt.repository;

import com.fstt.entity.HistoCarb;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.Date;
import java.util.List;

@ApplicationScoped
@Transactional
public class HistoCarbRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public HistoCarb findById(Long id) {
        return entityManager.find(HistoCarb.class, id);
    }

    public List<HistoCarb> findAll() {
        return entityManager.createQuery("SELECT h FROM HistoCarb h", HistoCarb.class)
                .getResultList();
    }

    public void save(HistoCarb histoCarb) {
        entityManager.persist(histoCarb);
    }

    public void update(HistoCarb histoCarb) {
        entityManager.merge(histoCarb);
    }

    public void delete(Long id) {
        HistoCarb histoCarb = findById(id);
        if (histoCarb != null) {
            entityManager.remove(histoCarb);
        }
    }

    public List<HistoCarb> findByStationAndDate(Long stationId, Date date) {
        return entityManager.createQuery(
                        "SELECT h FROM HistoCarb h WHERE h.station.id = :stationId AND h.datePrix = :date",
                        HistoCarb.class)
                .setParameter("stationId", stationId)
                .setParameter("date", date)
                .getResultList();
    }

    public List<HistoCarb> findByStation(Long stationId) {
        return entityManager.createQuery(
                        "SELECT h FROM HistoCarb h WHERE h.station.id = :stationId ORDER BY h.datePrix DESC",
                        HistoCarb.class)
                .setParameter("stationId", stationId)
                .getResultList();
    }
}