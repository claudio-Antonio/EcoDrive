import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AlertService } from '../../services/alert.service';
import { IncidentAlertResponseDTO } from '../../models/models';

@Component({
  selector: 'app-alerts',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './alerts.component.html',
  styleUrl: './alerts.component.scss'
})
export class AlertsComponent implements OnInit {
  alerts: IncidentAlertResponseDTO[] = [];
  loading = true;
  toast: { message: string; type: 'success' | 'error' } | null = null;

  constructor(private alertService: AlertService) {}

  ngOnInit() { this.load(); }

  load() {
    this.loading = true;
    this.alertService.getAll().subscribe({
      next: data => { this.alerts = data.sort((a, b) => new Date(b.createdAt).getTime() - new Date(a.createdAt).getTime()); this.loading = false; },
      error: ()   => { this.loading = false; }
    });
  }

  delete(id: number) {
    if (!confirm('Confirmar exclusão do alerta?')) return;
    this.alertService.delete(id).subscribe({
      next: () => { this.showToast('Alerta removido com sucesso', 'success'); this.load(); },
      error: () => { this.showToast('Erro ao remover alerta', 'error'); }
    });
  }

  showToast(message: string, type: 'success' | 'error') {
    this.toast = { message, type };
    setTimeout(() => this.toast = null, 3000);
  }
}
