import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { IncidentAlertResponseDTO } from '../models/models';

@Injectable({ providedIn: 'root' })
export class AlertService {
  private readonly url = '/api/analytics/alerts';

  constructor(private http: HttpClient) {}

  getAll(): Observable<IncidentAlertResponseDTO[]> {
    return this.http.get<IncidentAlertResponseDTO[]>(this.url);
  }

  getById(id: number): Observable<IncidentAlertResponseDTO> {
    return this.http.get<IncidentAlertResponseDTO>(`${this.url}/${id}`);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}
