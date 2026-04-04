import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { VehicleActivityService } from '../../services/vehicle-activity.service';
import { VehicleActivityResponseDTO } from '../../models/models';

@Component({
  selector: 'app-vehicle-history',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './vehicle-history.component.html',
  styleUrl: './vehicle-history.component.scss'
})
export class VehicleHistoryComponent {
  vehicleId = '';
  activities: VehicleActivityResponseDTO[] = [];
  loading = false;
  searched = false;

  constructor(private vehicleService: VehicleActivityService) {}

  search() {
    if (!this.vehicleId.trim()) return;
    this.loading = true;
    this.searched = true;
    this.vehicleService.getHistory(this.vehicleId.trim()).subscribe({
      next: data => { this.activities = data; this.loading = false; },
      error: ()   => { this.activities = []; this.loading = false; }
    });
  }

  getStatusLabel(speed: number, fuel: number): string {
    if (speed > 100) return 'OVERSPEEDING';
    if (fuel < 15)   return 'LOW_FUEL';
    return 'NORMAL';
  }

  getStatusClass(speed: number, fuel: number): string {
    const s = this.getStatusLabel(speed, fuel);
    if (s === 'OVERSPEEDING') return 'badge-critical';
    if (s === 'LOW_FUEL')     return 'badge-warning';
    return 'badge-normal';
  }
}
