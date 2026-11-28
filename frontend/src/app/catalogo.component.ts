import { Component, OnInit } from '@angular/core';
import { ApiService, Opera } from './api.service';

@Component({
  selector: 'app-catalogo',
  standalone: true,
  template: `
    <h2>Catalogo opere</h2>
    @for (o of opere; track o.id) {
      <div class="card">
        <strong>{{ o.titolo }}</strong> - {{ o.autore }} ({{ o.anno }})
        <p>{{ o.descrizione }}</p>
      </div>
    }
  `
})
export class CatalogoComponent implements OnInit {
  opere: Opera[] = [];

  constructor(private api: ApiService) {}

  ngOnInit() {
    this.api.getOpere().subscribe(o => this.opere = o);
  }
}
