import { Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';

export const routes: Routes = [
  {
    path: '',
    redirectTo: '/dashboard',
    pathMatch: 'full'
  },
  {
    path: 'login',
    loadComponent: () => import('./components/auth/login/login.component').then(m => m.LoginComponent)
  },
  {
    path: 'register',
    loadComponent: () => import('./components/auth/register/register.component').then(m => m.RegisterComponent)
  },
  {
    path: 'dashboard',
    loadComponent: () => import('./components/dashboard/dashboard.component').then(m => m.DashboardComponent),
    canActivate: [AuthGuard]
  },
  {
    path: 'parcels',
    children: [
      {
        path: '',
        loadComponent: () => import('./components/parcels/parcel-list/parcel-list.component').then(m => m.ParcelListComponent)
      },
      {
        path: 'book',
        loadComponent: () => import('./components/parcels/parcel-booking/parcel-booking.component').then(m => m.ParcelBookingComponent)
      },
      {
        path: ':id',
        loadComponent: () => import('./components/parcels/parcel-detail/parcel-detail.component').then(m => m.ParcelDetailComponent)
      }
    ],
    canActivate: [AuthGuard]
  },
  {
    path: 'tracking',
    loadComponent: () => import('./components/tracking/tracking.component').then(m => m.TrackingComponent)
  },
  {
    path: 'admin',
    loadComponent: () => import('./components/admin/admin-dashboard/admin-dashboard.component').then(m => m.AdminDashboardComponent),
    canActivate: [AuthGuard]
  },
  {
    path: '**',
    redirectTo: '/dashboard'
  }
];