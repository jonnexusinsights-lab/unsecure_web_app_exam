import { Routes } from '@angular/router';
import { LoginComponent } from './components/login/login.component';
import { CatalogoComponent } from './components/catalogo/catalogo.component';
import { CheckoutComponent } from './components/checkout/checkout.component';
import { OrdenDetalleComponent } from './components/orden-detalle/orden-detalle.component';

export const routes: Routes = [
  { path: '', redirectTo: '/catalogo', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  { path: 'catalogo', component: CatalogoComponent },
  { path: 'checkout', component: CheckoutComponent },
  { path: 'ordenes/:id', component: OrdenDetalleComponent },
  { path: 'ordenes', redirectTo: '/ordenes/1', pathMatch: 'full' },
  { path: '**', redirectTo: '/catalogo' }
];
