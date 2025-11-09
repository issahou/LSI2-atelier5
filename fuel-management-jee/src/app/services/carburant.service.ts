import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Carburant, CarburantForm } from '../models/carburant.model';

@Injectable({
  providedIn: 'root'
})
export class CarburantService {
  private apiUrl = 'http://localhost:8080/fuelmanagement/rest/carburants';

  constructor(private http: HttpClient) { }

  getAllCarburants(): Observable<Carburant[]> {
    return this.http.get<Carburant[]>(this.apiUrl);
  }

  createCarburant(carburant: CarburantForm): Observable<Carburant> {
    return this.http.post<Carburant>(this.apiUrl, carburant);
  }

  updateCarburant(id: number, carburant: CarburantForm): Observable<Carburant> {
    return this.http.put<Carburant>(`${this.apiUrl}/${id}`, carburant);
  }

  deleteCarburant(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}