import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatGridListModule } from '@angular/material/grid-list';
import { MatTableModule } from '@angular/material/table';
import { MatChipsModule } from '@angular/material/chips';
import { ParcelService } from '../../services/parcel.service';
import { AuthService } from '../../services/auth.service';
import { Parcel, ParcelStatus } from '../../models/parcel.model';
import { User } from '../../models/user.model';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [
    CommonModule,
    RouterLink,
    MatCardModule,
    MatButtonModule,
    MatIconModule,
    MatGridListModule,
    MatTableModule,
    MatChipsModule
  ],
  template: `
    <div class="dashboard-container">
      <h1>Welcome, {{ currentUser?.firstName }}!</h1>
      
      <!-- Quick Stats -->
      <mat-grid-list cols="4" rowHeight="120px" gutterSize="16px" class="stats-grid">
        <mat-grid-tile>
          <mat-card class="status-card">
            <mat-card-content>
              <div class="stat-number">{{ stats.total }}</div>
              <div class="stat-label">Total Parcels</div>
            </mat-card-content>
          </mat-card>
        </mat-grid-tile>
        
        <mat-grid-tile>
          <mat-card class="status-card status-in-transit">
            <mat-card-content>
              <div class="stat-number">{{ stats.inTransit }}</div>
              <div class="stat-label">In Transit</div>
            </mat-card-content>
          </mat-card>
        </mat-grid-tile>
        
        <mat-grid-tile>
          <mat-card class="status-card status-delivered">
            <mat-card-content>
              <div class="stat-number">{{ stats.delivered }}</div>
              <div class="stat-label">Delivered</div>
            </mat-card-content>
          </mat-card>
        </mat-grid-tile>
        
        <mat-grid-tile>
          <mat-card class="status-card status-pending">
            <mat-card-content>
              <div class="stat-number">{{ stats.pending }}</div>
              <div class="stat-label">Pending</div>
            </mat-card-content>
          </mat-card>
        </mat-grid-tile>
      </mat-grid-list>

      <!-- Quick Actions -->
      <mat-card class="dashboard-card">
        <mat-card-header>
          <mat-card-title>Quick Actions</mat-card-title>
        </mat-card-header>
        <mat-card-content>
          <div class="action-buttons">
            <button mat-raised-button color="primary" routerLink="/parcels/book">
              <mat-icon>add_box</mat-icon>
              Book New Parcel
            </button>
            <button mat-raised-button color="accent" routerLink="/tracking">
              <mat-icon>track_changes</mat-icon>
              Track Parcel
            </button>
            <button mat-raised-button routerLink="/parcels">
              <mat-icon>inventory_2</mat-icon>
              View All Parcels
            </button>
          </div>
        </mat-card-content>
      </mat-card>

      <!-- Recent Parcels -->
      <mat-card class="dashboard-card">
        <mat-card-header>
          <mat-card-title>Recent Parcels</mat-card-title>
          <mat-card-subtitle>Your latest parcel activities</mat-card-subtitle>
        </mat-card-header>
        <mat-card-content>
          <div *ngIf="loading" class="loading">Loading...</div>
          <div *ngIf="!loading && recentParcels.length === 0" class="no-data">
            No parcels found. <a routerLink="/parcels/book">Book your first parcel</a>
          </div>
          
          <table mat-table [dataSource]="recentParcels" *ngIf="!loading && recentParcels.length > 0">
            <ng-container matColumnDef="trackingNumber">
              <th mat-header-cell *matHeaderCellDef>Tracking Number</th>
              <td mat-cell *matCellDef="let parcel">{{ parcel.trackingNumber }}</td>
            </ng-container>

            <ng-container matColumnDef="receiver">
              <th mat-header-cell *matHeaderCellDef>Receiver</th>
              <td mat-cell *matCellDef="let parcel">{{ parcel.receiverName }}</td>
            </ng-container>

            <ng-container matColumnDef="status">
              <th mat-header-cell *matHeaderCellDef>Status</th>
              <td mat-cell *matCellDef="let parcel">
                <mat-chip [class]="'status-' + parcel.status.toLowerCase()">
                  {{ parcel.status | titlecase }}
                </mat-chip>
              </td>
            </ng-container>

            <ng-container matColumnDef="createdAt">
              <th mat-header-cell *matHeaderCellDef>Created</th>
              <td mat-cell *matCellDef="let parcel">{{ parcel.createdAt | date:'short' }}</td>
            </ng-container>

            <ng-container matColumnDef="actions">
              <th mat-header-cell *matHeaderCellDef>Actions</th>
              <td mat-cell *matCellDef="let parcel">
                <button mat-button color="primary" [routerLink]="['/parcels', parcel.trackingNumber]">
                  View Details
                </button>
              </td>
            </ng-container>

            <tr mat-header-row *matHeaderRowDef="displayedColumns"></tr>
            <tr mat-row *matRowDef="let row; columns: displayedColumns;"></tr>
          </table>
        </mat-card-content>
      </mat-card>
    </div>
  `,
  styles: [`
    .dashboard-container {
      padding: 20px;
    }

    .stats-grid {
      margin: 20px 0;
    }

    .status-card {
      width: 100%;
      height: 100%;
      display: flex;
      align-items: center;
      justify-content: center;
    }

    .stat-number {
      font-size: 2rem;
      font-weight: bold;
      text-align: center;
    }

    .stat-label {
      font-size: 0.9rem;
      text-align: center;
      margin-top: 8px;
    }

    .action-buttons {
      display: flex;
      gap: 16px;
      flex-wrap: wrap;
    }

    .action-buttons button {
      min-width: 150px;
    }

    .loading, .no-data {
      text-align: center;
      padding: 40px;
      color: #666;
    }

    .no-data a {
      color: #3f51b5;
      text-decoration: none;
    }

    .no-data a:hover {
      text-decoration: underline;
    }

    table {
      width: 100%;
    }

    .mat-mdc-chip {
      font-size: 0.8rem;
    }

    @media (max-width: 1024px) {
      .stats-grid {
        grid-template-columns: repeat(2, 1fr) !important;
      }
    }

    @media (max-width: 768px) {
      .stats-grid {
        grid-template-columns: 1fr !important;
      }
      
      .action-buttons {
        flex-direction: column;
      }
      
      .action-buttons button {
        width: 100%;
      }
    }
  `]
})
export class DashboardComponent implements OnInit {
  currentUser: User | null = null;
  recentParcels: Parcel[] = [];
  loading = true;
  displayedColumns: string[] = ['trackingNumber', 'receiver', 'status', 'createdAt', 'actions'];
  
  stats = {
    total: 0,
    pending: 0,
    inTransit: 0,
    delivered: 0
  };

  constructor(
    private parcelService: ParcelService,
    private authService: AuthService
  ) {}

  ngOnInit() {
    this.loadUserData();
    this.loadRecentParcels();
  }

  private loadUserData() {
    this.authService.getCurrentUser().subscribe(user => {
      this.currentUser = user;
    });
  }

  private loadRecentParcels() {
    this.parcelService.getUserParcels().subscribe({
      next: (parcels) => {
        this.recentParcels = parcels.slice(0, 5); // Show only 5 recent parcels
        this.calculateStats(parcels);
        this.loading = false;
      },
      error: (error) => {
        console.error('Error loading parcels:', error);
        this.loading = false;
      }
    });
  }

  private calculateStats(parcels: Parcel[]) {
    this.stats.total = parcels.length;
    this.stats.pending = parcels.filter(p => p.status === ParcelStatus.PENDING).length;
    this.stats.inTransit = parcels.filter(p => 
      p.status === ParcelStatus.IN_TRANSIT || 
      p.status === ParcelStatus.PICKED_UP || 
      p.status === ParcelStatus.OUT_FOR_DELIVERY
    ).length;
    this.stats.delivered = parcels.filter(p => p.status === ParcelStatus.DELIVERED).length;
  }
}