import { Component, OnInit } from '@angular/core';
import { ApiService, Statistiche } from './api.service';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  template: `
    <h2>Dashboard</h2>
    @if (stat) {
      <div class="card">Opere in catalogo: <strong>{{ stat.totaleOpere }}</strong></div>
      <div class="card">Prenotazioni: <strong>{{ stat.totalePrenotazioni }}</strong></div>
      <div class="card">Posti prenotati: <strong>{{ stat.totalePostiPrenotati }}</strong></div>
      <div class="card">Feedback ricevuti: <strong>{{ stat.totaleFeedback }}</strong></div>
      <div class="card">Voto medio: <strong>{{ stat.votoMedio }}</strong></div>
    }
  `
})
export class DashboardComponent implements OnInit {
  stat: Statistiche | null = null;

  constructor(private api: ApiService) {}

  ngOnInit() {
    this.api.getStatistiche().subscribe(s => this.stat = s);
  }
}
