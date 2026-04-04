import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { AlertService } from '../../services/alert.service';
import { IncidentAlertResponseDTO } from '../../models/models';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.scss'
})
export class DashboardComponent implements OnInit {
  alerts: IncidentAlertResponseDTO[] = [];
  loading = true;

  get criticalCount() { return this.alerts.filter(a => a.severity === 'CRITICAL').length; }
  get warningCount()  { return this.alerts.filter(a => a.severity === 'WARNING').length; }
  get totalCount()    { return this.alerts.length; }
  get recentAlerts()  { return [...this.alerts].sort((a, b) => new Date(b.createdAt).getTime() - new Date(a.createdAt).getTime()).slice(0, 5); }

  constructor(private alertService: AlertService) {}

  ngOnInit() {
    this.alertService.getAll().subscribe({
      next: data => { this.alerts = data; this.loading = false; },
      error: ()   => { this.loading = false; }
    });
  }
}
