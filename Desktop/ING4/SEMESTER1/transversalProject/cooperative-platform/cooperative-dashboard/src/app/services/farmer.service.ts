import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Farmer {
  id?: number;
  fullName: string;
  phoneNumber: string;
  qrCode?: string;
  location: string;
  language: string;
  cooperativeId?: number;
}

@Injectable({
  providedIn: 'root'
})
export class FarmerService {
  private apiUrl = 'http://localhost:8080/api/cooperative/farmers';

  constructor(private http: HttpClient) {}

  getAllFarmers(): Observable<Farmer[]> {
    return this.http.get<Farmer[]>(this.apiUrl);
  }

  getFarmerById(id: number): Observable<Farmer> {
    return this.http.get<Farmer>(`${this.apiUrl}/${id}`);
  }

  createFarmer(farmer: Farmer): Observable<Farmer> {
    return this.http.post<Farmer>(this.apiUrl, farmer);
  }

  updateFarmer(id: number, farmer: Farmer): Observable<Farmer> {
    return this.http.put<Farmer>(`${this.apiUrl}/${id}`, farmer);
  }

  deleteFarmer(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
