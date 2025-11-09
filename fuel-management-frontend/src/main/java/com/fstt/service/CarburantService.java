package com.fstt.service;

import com.fstt.entity.Carburant;
import com.fstt.repository.CarburantRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;

@ApplicationScoped
public class CarburantService {

    @Inject
    private CarburantRepository carburantRepository;

    public Carburant getCarburantById(Long id) {
        return carburantRepository.findById(id);
    }

    public List<Carburant> getAllCarburants() {
        return carburantRepository.findAll();
    }

    public void createCarburant(Carburant carburant) {
        carburantRepository.save(carburant);
    }

    public void updateCarburant(Carburant carburant) {
        carburantRepository.update(carburant);
    }

    public void deleteCarburant(Long id) {
        carburantRepository.delete(id);
    }
}