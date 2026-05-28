import { Routes } from '@angular/router';
import { LoginComponent } from './components/login/login.component';
import { DashboardComponent } from './components/dashboard/dashboard.component';
import { RoomBookingComponent } from './components/room-booking/room-booking.component';
import { AddCustomerComponent } from './components/add-customer/add-customer.component';

export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  { path: 'dashboard', component: DashboardComponent },
  { path: 'booking', component: RoomBookingComponent },
  { path: 'add-customer', component: AddCustomerComponent }
];
