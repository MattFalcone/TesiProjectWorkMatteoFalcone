import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Opera { id: number; titolo: string; autore: string; anno: number; descrizione: string; }
export interface Evento { id: number; titolo: string; data: string; postiTotali: number; postiDisponibili: number; }
export interface Prenotazione { eventoId: number; nome: string; email: string; numeroPosti: number; }
export interface Feedback { nome: string; voto: number; commento: string; }
export interface Statistiche {
  totaleOpere: number; totalePrenotazioni: number; totalePostiPrenotati: number;
  totaleFeedback: number; votoMedio: number;
}

@Injectable({ providedIn: 'root' })
export class ApiService {
  private base = 'http://localhost:8080/api';

  constructor(private http: HttpClient) {}

  getOpere(): Observable<Opera[]> { return this.http.get<Opera[]>(`${this.base}/opere`); }
  getEventi(): Observable<Evento[]> { return this.http.get<Evento[]>(`${this.base}/eventi`); }
  prenota(p: Prenotazione): Observable<unknown> { return this.http.post(`${this.base}/prenotazioni`, p); }
  getFeedback(): Observable<Feedback[]> { return this.http.get<Feedback[]>(`${this.base}/feedback`); }
  inviaFeedback(f: Feedback): Observable<unknown> { return this.http.post(`${this.base}/feedback`, f); }
  getStatistiche(): Observable<Statistiche> { return this.http.get<Statistiche>(`${this.base}/statistiche`); }
}
