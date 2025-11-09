package com.fstt.repository;

import com.fstt.entity.Carburant;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
@Transactional
public class CarburantRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Carburant findById(Long id) {
        return entityManager.find(Carburant.class, id);
    }

    public List<Carburant> findAll() {
        return entityManager.createQuery("SELECT c FROM Carburant c", Carburant.class)
                .getResultList();
    }

    public void save(Carburant carburant) {
        entityManager.persist(carburant);
    }

    public void update(Carburant carburant) {
        entityManager.merge(carburant);
    }

    public void delete(Long id) {
        Carburant carburant = findById(id);
        if (carburant != null) {
            entityManager.remove(carburant);
        }
    }
}