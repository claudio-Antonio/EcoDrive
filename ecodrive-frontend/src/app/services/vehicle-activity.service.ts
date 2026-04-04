import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { VehicleActivityResponseDTO } from '../models/models';

@Injectable({ providedIn: 'root' })
export class VehicleActivityService {
  private readonly url = '/api/analytics/vehicles';

  constructor(private http: HttpClient) {}

  getHistory(vehicleId: string): Observable<VehicleActivityResponseDTO[]> {
    return this.http.get<VehicleActivityResponseDTO[]>(`${this.url}/${vehicleId}`);
  }
}
