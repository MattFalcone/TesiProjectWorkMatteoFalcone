import { Component } from '@angular/core';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, RouterLink, RouterLinkActive],
  template: `
    <nav>
      <a routerLink="/catalogo" routerLinkActive="active">Catalogo</a>
      <a routerLink="/eventi" routerLinkActive="active">Eventi</a>
      <a routerLink="/feedback" routerLinkActive="active">Feedback</a>
      <a routerLink="/dashboard" routerLinkActive="active">Dashboard</a>
    </nav>
    <main><router-outlet></router-outlet></main>
  `
})
export class AppComponent {}
