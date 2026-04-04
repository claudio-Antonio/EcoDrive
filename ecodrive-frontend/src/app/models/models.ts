export interface TelemetryDTO {
  vehicleId: string;
  speed: number;
  fuelLevel: number;
  latitude: number;
  longitude: number;
  timestamp: string;
}

export interface VehicleActivityResponseDTO {
  id: number;
  vehicleId: string;
  speed: number;
  fuelLevel: number;
  latitude: number;
  longitude: number;
  timestamp: string;
}

export interface IncidentAlertResponseDTO {
  id: number;
  vehicleId: string;
  description: string;
  severity: 'CRITICAL' | 'WARNING';
  createdAt: string;
}
