package com.fstt.service;

import com.fstt.entity.Station;
import com.fstt.repository.StationRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;

@ApplicationScoped
public class StationService {

    @Inject
    private StationRepository stationRepository;

    public Station getStationById(Long id) {
        return stationRepository.findById(id);
    }

    public List<Station> getAllStations() {
        return stationRepository.findAll();
    }

    public void createStation(Station station) {
        stationRepository.save(station);
    }

    public void updateStation(Station station) {
        stationRepository.update(station);
    }

    public void deleteStation(Long id) {
        stationRepository.delete(id);
    }
}