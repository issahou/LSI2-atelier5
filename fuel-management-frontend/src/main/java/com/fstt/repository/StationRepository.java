package com.fstt.repository;

import com.fstt.entity.Station;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
@Transactional
public class StationRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Station findById(Long id) {
        return entityManager.find(Station.class, id);
    }

    public List<Station> findAll() {
        return entityManager.createQuery("SELECT s FROM Station s", Station.class)
                .getResultList();
    }

    public void save(Station station) {
        entityManager.persist(station);
    }

    public void update(Station station) {
        entityManager.merge(station);
    }

    public void delete(Long id) {
        Station station = findById(id);
        if (station != null) {
            entityManager.remove(station);
        }
    }
}