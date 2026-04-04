import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { TelemetryDTO } from '../models/models';

@Injectable({ providedIn: 'root' })
export class TelemetryService {
  private readonly url = '/api/ingestion/telemetry';

  constructor(private http: HttpClient) {}

  send(data: TelemetryDTO): Observable<void> {
    return this.http.post<void>(this.url, data);
  }
}
