import { Routes } from '@angular/router';
import { CatalogoComponent } from './catalogo.component';
import { EventiComponent } from './eventi.component';
import { FeedbackComponent } from './feedback.component';
import { DashboardComponent } from './dashboard.component';

export const routes: Routes = [
  { path: '', redirectTo: 'catalogo', pathMatch: 'full' },
  { path: 'catalogo', component: CatalogoComponent },
  { path: 'eventi', component: EventiComponent },
  { path: 'feedback', component: FeedbackComponent },
  { path: 'dashboard', component: DashboardComponent }
];
