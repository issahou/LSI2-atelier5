package com.fstt.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "histocarb")
public class HistoCarb implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "station_id", nullable = false)
    @JsonIgnore  // ← AJOUTÉ ICI
    private Station station;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "carburant_id", nullable = false)
    @JsonIgnore  // ← AJOUTÉ ICI
    private Carburant carburant;

    @Column(name = "prix", nullable = false, precision = 10, scale = 3)
    private BigDecimal prix;

    @Temporal(TemporalType.DATE)
    @Column(name = "date_prix", nullable = false)
    private Date datePrix;

    public HistoCarb() {}

    public HistoCarb(Station station, Carburant carburant, BigDecimal prix, Date datePrix) {
        this.station = station;
        this.carburant = carburant;
        this.prix = prix;
        this.datePrix = datePrix;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Station getStation() { return station; }
    public void setStation(Station station) { this.station = station; }

    public Carburant getCarburant() { return carburant; }
    public void setCarburant(Carburant carburant) { this.carburant = carburant; }

    public BigDecimal getPrix() { return prix; }
    public void setPrix(BigDecimal prix) { this.prix = prix; }

    public Date getDatePrix() { return datePrix; }
    public void setDatePrix(Date datePrix) { this.datePrix = datePrix; }
}