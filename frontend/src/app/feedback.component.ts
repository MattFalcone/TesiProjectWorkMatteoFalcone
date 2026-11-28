import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ApiService, Feedback } from './api.service';

@Component({
  selector: 'app-feedback',
  standalone: true,
  imports: [FormsModule],
  template: `
    <h2>Feedback</h2>
    <div class="card">
      <label>Nome</label>
      <input [(ngModel)]="nome">
      <label>Voto (1-5)</label>
      <input [(ngModel)]="voto" type="number" min="1" max="5">
      <label>Commento</label>
      <textarea [(ngModel)]="commento"></textarea>
      <button (click)="invia()">Invia</button>
      <p [class]="isErrore ? 'err' : 'ok'">{{ messaggio }}</p>
    </div>

    @for (f of feedback; track $index) {
      <div class="card">
        <strong>{{ f.nome }}</strong> - voto {{ f.voto }}/5
        <p>{{ f.commento }}</p>
      </div>
    }
  `
})
export class FeedbackComponent implements OnInit {
  feedback: Feedback[] = [];
  nome = '';
  voto = 5;
  commento = '';
  messaggio = '';
  isErrore = false;

  constructor(private api: ApiService) {}

  ngOnInit() {
    this.carica();
  }

  carica() {
    this.api.getFeedback().subscribe(f => this.feedback = f);
  }

  invia() {
    this.api.inviaFeedback({ nome: this.nome, voto: this.voto, commento: this.commento }).subscribe({
      next: () => {
        this.isErrore = false;
        this.messaggio = 'Grazie per il feedback!';
        this.nome = '';
        this.commento = '';
        this.carica();
      },
      error: err => {
        this.isErrore = true;
        this.messaggio = err.error?.errore ?? 'Errore durante l\'invio';
      }
    });
  }
}
