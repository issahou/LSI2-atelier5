import { Station } from './station.model';
import { Carburant } from './carburant.model';

export interface HistoCarb {
  id?: number;
  prix: number;
  datePrix: string;
  station: Station;
  carburant: Carburant;
}

export interface PrixForm {
  stationId: number;
  carburantId: number;
  prix: number;
  datePrix: string;
}