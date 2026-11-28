import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ApiService, Evento } from './api.service';

@Component({
  selector: 'app-eventi',
  standalone: true,
  imports: [FormsModule],
  template: `
    <h2>Eventi e prenotazioni</h2>
    @for (e of eventi; track e.id) {
      <div class="card">
        <strong>{{ e.titolo }}</strong> - {{ e.data }}<br>
        Posti disponibili: {{ e.postiDisponibili }} / {{ e.postiTotali }}
      </div>
    }

    <h3>Prenota</h3>
    <div class="card">
      <label>Evento</label>
      <select [(ngModel)]="eventoId">
        @for (e of eventi; track e.id) {
          <option [ngValue]="e.id">{{ e.titolo }}</option>
        }
      </select>
      <label>Nome</label>
      <input [(ngModel)]="nome">
      <label>Email</label>
      <input [(ngModel)]="email" type="email">
      <label>Numero posti</label>
      <input [(ngModel)]="numeroPosti" type="number" min="1">
      <button (click)="prenota()">Prenota</button>
      <p [class]="isErrore ? 'err' : 'ok'">{{ messaggio }}</p>
    </div>
  `
})
export class EventiComponent implements OnInit {
  eventi: Evento[] = [];
  eventoId: number | null = null;
  nome = '';
  email = '';
  numeroPosti = 1;
  messaggio = '';
  isErrore = false;

  constructor(private api: ApiService) {}

  ngOnInit() {
    this.carica();
  }

  carica() {
    this.api.getEventi().subscribe(e => {
      this.eventi = e;
      if (this.eventoId === null && e.length > 0) {
        this.eventoId = e[0].id;
      }
    });
  }

  prenota() {
    if (this.eventoId === null) { return; }
    this.api.prenota({
      eventoId: this.eventoId, nome: this.nome, email: this.email, numeroPosti: this.numeroPosti
    }).subscribe({
      next: () => {
        this.isErrore = false;
        this.messaggio = 'Prenotazione effettuata!';
        this.carica();
      },
      error: err => {
        this.isErrore = true;
        this.messaggio = err.error?.errore ?? 'Errore durante la prenotazione';
      }
    });
  }
}
