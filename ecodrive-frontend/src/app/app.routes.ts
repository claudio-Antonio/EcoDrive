import { Routes } from '@angular/router';
import { DashboardComponent } from './pages/dashboard/dashboard.component';
import { AlertsComponent } from './pages/alerts/alerts.component';
import { VehicleHistoryComponent } from './pages/vehicle-history/vehicle-history.component';
import { SendTelemetryComponent } from './pages/send-telemetry/send-telemetry.component';

export const routes: Routes = [
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
  { path: 'dashboard', component: DashboardComponent },
  { path: 'alerts', component: AlertsComponent },
  { path: 'vehicles', component: VehicleHistoryComponent },
  { path: 'send', component: SendTelemetryComponent },
];
