package com.fstt.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "carburant")
public class Carburant implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom", nullable = false, unique = true, length = 50)
    private String nom;

    @Column(name = "description", length = 200)
    private String description;

    @OneToMany(mappedBy = "carburant", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore  // ← AJOUTÉ ICI
    private List<HistoCarb> historiquesPrix;

    public Carburant() {}

    public Carburant(String nom, String description) {
        this.nom = nom;
        this.description = description;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<HistoCarb> getHistoriquesPrix() { return historiquesPrix; }
    public void setHistoriquesPrix(List<HistoCarb> historiquesPrix) {
        this.historiquesPrix = historiquesPrix;
    }
}