export interface Station {
  id?: number;
  nom: string;
  adresse: string;
  ville: string;
}

export interface StationForm {
  nom: string;
  adresse: string;
  ville: string;
}