import { Component, OnInit } from '@angular/core';
import { Station, StationForm } from '../../models/station.model';
import { StationService } from '../../services/station.service';

@Component({
  selector: 'app-station-list',
  templateUrl: './station-list.component.html',
  styleUrls: ['./station-list.component.css']
  // ⚠️ NE PAS mettre 'standalone: true'
})
export class StationListComponent implements OnInit {
  stations: Station[] = [];
  selectedStation: Station | null = null;
  showForm = false;
  isEditing = false;

  stationForm: StationForm = {
    nom: '',
    adresse: '',
    ville: ''
  };

  constructor(private stationService: StationService) { }

  ngOnInit(): void {
    this.loadStations();
  }

  loadStations(): void {
    this.stationService.getAllStations().subscribe({
      next: (data) => this.stations = data,
      error: (error) => console.error('Erreur:', error)
    });
  }

  showAddForm(): void {
    this.showForm = true;
    this.isEditing = false;
    this.stationForm = { nom: '', adresse: '', ville: '' };
  }

  showEditForm(station: Station): void {
    this.showForm = true;
    this.isEditing = true;
    this.selectedStation = station;
    this.stationForm = {
      nom: station.nom,
      adresse: station.adresse,
      ville: station.ville
    };
  }

  saveStation(): void {
    if (this.isEditing && this.selectedStation) {
      this.stationService.updateStation(this.selectedStation.id!, this.stationForm)
        .subscribe({
          next: () => {
            this.loadStations();
            this.cancelForm();
          },
          error: (error) => console.error('Erreur modification:', error)
        });
    } else {
      this.stationService.createStation(this.stationForm)
        .subscribe({
          next: () => {
            this.loadStations();
            this.cancelForm();
          },
          error: (error) => console.error('Erreur création:', error)
        });
    }
  }

  deleteStation(id: number): void {
    if (confirm('Êtes-vous sûr de vouloir supprimer cette station ?')) {
      this.stationService.deleteStation(id).subscribe({
        next: () => {
          this.loadStations();
          this.selectedStation = null;
        },
        error: (error) => console.error('Erreur suppression:', error)
      });
    }
  }

  cancelForm(): void {
    this.showForm = false;
    this.isEditing = false;
    this.selectedStation = null;
    this.stationForm = { nom: '', adresse: '', ville: '' };
  }
}