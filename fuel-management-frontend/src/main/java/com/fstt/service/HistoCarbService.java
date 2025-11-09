package com.fstt.service;

import com.fstt.entity.HistoCarb;
import com.fstt.repository.HistoCarbRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;

@ApplicationScoped
public class HistoCarbService {

    @Inject
    private HistoCarbRepository histoCarbRepository;

    public HistoCarb getHistoCarbById(Long id) {
        return histoCarbRepository.findById(id);
    }

    public List<HistoCarb> getAllHistoCarb() {
        return histoCarbRepository.findAll();
    }

    public void createHistoCarb(HistoCarb histoCarb) {
        histoCarbRepository.save(histoCarb);
    }

    public void updateHistoCarb(HistoCarb histoCarb) {
        histoCarbRepository.update(histoCarb);
    }

    public void deleteHistoCarb(Long id) {
        histoCarbRepository.delete(id);
    }

    // Méthode supplémentaire pour récupérer l'historique d'une station
    public List<HistoCarb> getHistoCarbByStation(Long stationId) {
        return histoCarbRepository.findByStation(stationId);
    }
}