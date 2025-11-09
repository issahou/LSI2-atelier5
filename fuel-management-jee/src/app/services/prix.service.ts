import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { HistoCarb, PrixForm } from '../models/histocarb.model';

@Injectable({
  providedIn: 'root'
})
export class PrixService {
  private apiUrl = 'http://localhost:8080/fuelmanagement/rest/histocarb';

  constructor(private http: HttpClient) { }

  getAllPrix(): Observable<HistoCarb[]> {
    return this.http.get<HistoCarb[]>(this.apiUrl);
  }

  getPrixByStation(stationId: number): Observable<HistoCarb[]> {
    return this.http.get<HistoCarb[]>(`${this.apiUrl}/station/${stationId}`);
  }

  createPrix(prix: PrixForm): Observable<HistoCarb> {
    return this.http.post<HistoCarb>(this.apiUrl, prix);
  }

  updatePrix(id: number, prix: PrixForm): Observable<HistoCarb> {
    return this.http.put<HistoCarb>(`${this.apiUrl}/${id}`, prix);
  }

  deletePrix(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}