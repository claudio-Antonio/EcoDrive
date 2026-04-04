import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, Validators } from '@angular/forms';
import { TelemetryService } from '../../services/telemetry.service';

@Component({
  selector: 'app-send-telemetry',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './send-telemetry.component.html',
  styleUrl: './send-telemetry.component.scss'
})
export class SendTelemetryComponent {
  loading = false;
  toast: { message: string; type: 'success' | 'error' } | null = null;

  form = this.fb.group({
    vehicleId: ['', Validators.required],
    speed:     [null, [Validators.required, Validators.min(0)]],
    fuelLevel: [null, [Validators.required, Validators.min(0), Validators.max(100)]],
    latitude:  [null, [Validators.required, Validators.min(-90),  Validators.max(90)]],
    longitude: [null, [Validators.required, Validators.min(-180), Validators.max(180)]],
  });

  constructor(private fb: FormBuilder, private telemetryService: TelemetryService) {}

  submit() {
    if (this.form.invalid) { this.form.markAllAsTouched(); return; }
    this.loading = true;
    const payload = { ...this.form.value, timestamp: new Date().toISOString() } as any;
    this.telemetryService.send(payload).subscribe({
      next: () => {
        this.showToast('Telemetria enviada com sucesso!', 'success');
        this.form.reset();
        this.loading = false;
      },
      error: () => {
        this.showToast('Erro ao enviar telemetria.', 'error');
        this.loading = false;
      }
    });
  }

  showToast(message: string, type: 'success' | 'error') {
    this.toast = { message, type };
    setTimeout(() => this.toast = null, 3500);
  }

  isInvalid(field: string) {
    const c = this.form.get(field);
    return c?.invalid && c?.touched;
  }
}
