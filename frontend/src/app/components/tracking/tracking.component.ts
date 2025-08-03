import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatStepperModule } from '@angular/material/stepper';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { MatChipsModule } from '@angular/material/chips';
import { ParcelService } from '../../services/parcel.service';
import { TrackingEntry } from '../../models/tracking.model';

@Component({
  selector: 'app-tracking',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatCardModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule,
    MatIconModule,
    MatStepperModule,
    MatSnackBarModule,
    MatChipsModule
  ],
  template: `
    <div class="tracking-container">
      <mat-card class="tracking-card">
        <mat-card-header>
          <mat-card-title>Track Your Parcel</mat-card-title>
          <mat-card-subtitle>Enter your tracking number to see the current status</mat-card-subtitle>
        </mat-card-header>
        
        <mat-card-content>
          <form [formGroup]="trackingForm" (ngSubmit)="onTrack()">
            <mat-form-field class="full-width">
              <mat-label>Tracking Number</mat-label>
              <input matInput formControlName="trackingNumber" placeholder="e.g., TN1234567890123" required>
              <mat-error *ngIf="trackingForm.get('trackingNumber')?.hasError('required')">
                Tracking number is required
              </mat-error>
            </mat-form-field>

            <button mat-raised-button color="primary" type="submit" 
                    class="full-width mt-3" [disabled]="trackingForm.invalid || loading">
              <mat-icon *ngIf="loading">search</mat-icon>
              {{ loading ? 'Tracking...' : 'Track Parcel' }}
            </button>
          </form>
        </mat-card-content>
      </mat-card>

      <!-- Tracking Results -->
      <mat-card class="tracking-results" *ngIf="trackingHistory.length > 0">
        <mat-card-header>
          <mat-card-title>Tracking History</mat-card-title>
          <mat-card-subtitle>{{ searchedTrackingNumber }}</mat-card-subtitle>
        </mat-card-header>
        
        <mat-card-content>
          <mat-stepper orientation="vertical" [linear]="false">
            <mat-step *ngFor="let entry of trackingHistory; let i = index" 
                      [state]="getStepState(entry)" 
                      [completed]="i < trackingHistory.length - 1">
              <ng-template matStepLabel>
                <div class="step-header">
                  <span class="step-status">{{ entry.status | titlecase }}</span>
                  <span class="step-time">{{ entry.timestamp | date:'medium' }}</span>
                </div>
              </ng-template>
              
              <div class="step-content">
                <p class="step-description">{{ entry.description }}</p>
                <div class="step-details">
                  <span *ngIf="entry.location" class="step-location">
                    <mat-icon>location_on</mat-icon>
                    {{ entry.location }}
                  </span>
                  <span class="step-updated-by">
                    <mat-icon>person</mat-icon>
                    Updated by: {{ entry.updatedBy }}
                  </span>
                </div>
              </div>
            </mat-step>
          </mat-stepper>
        </mat-card-content>
      </mat-card>

      <!-- No Results -->
      <mat-card class="no-results" *ngIf="searched && trackingHistory.length === 0 && !loading">
        <mat-card-content>
          <div class="no-results-content">
            <mat-icon>search_off</mat-icon>
            <h3>No tracking information found</h3>
            <p>Please check your tracking number and try again.</p>
          </div>
        </mat-card-content>
      </mat-card>
    </div>
  `,
  styles: [`
    .tracking-container {
      max-width: 800px;
      margin: 0 auto;
      padding: 20px;
    }

    .tracking-card, .tracking-results, .no-results {
      margin-bottom: 20px;
    }

    .full-width {
      width: 100%;
    }

    .mt-3 {
      margin-top: 24px;
    }

    .step-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      width: 100%;
    }

    .step-status {
      font-weight: 600;
      font-size: 1.1rem;
    }

    .step-time {
      color: #666;
      font-size: 0.9rem;
    }

    .step-content {
      margin-top: 16px;
    }

    .step-description {
      font-size: 1rem;
      margin-bottom: 12px;
    }

    .step-details {
      display: flex;
      flex-direction: column;
      gap: 8px;
    }

    .step-location, .step-updated-by {
      display: flex;
      align-items: center;
      gap: 8px;
      color: #666;
      font-size: 0.9rem;
    }

    .step-location mat-icon, .step-updated-by mat-icon {
      font-size: 18px;
      width: 18px;
      height: 18px;
    }

    .no-results-content {
      text-align: center;
      padding: 40px;
    }

    .no-results-content mat-icon {
      font-size: 64px;
      width: 64px;
      height: 64px;
      color: #ccc;
    }

    .no-results-content h3 {
      margin: 16px 0 8px 0;
      color: #666;
    }

    .no-results-content p {
      color: #999;
    }

    /* Custom step states */
    .mat-step-header .mat-step-icon-state-pending {
      background-color: #ff9800;
    }

    .mat-step-header .mat-step-icon-state-in-transit {
      background-color: #2196f3;
    }

    .mat-step-header .mat-step-icon-state-delivered {
      background-color: #4caf50;
    }

    .mat-step-header .mat-step-icon-state-cancelled {
      background-color: #f44336;
    }

    @media (max-width: 768px) {
      .step-header {
        flex-direction: column;
        align-items: flex-start;
        gap: 4px;
      }
      
      .step-details {
        gap: 4px;
      }
    }
  `]
})
export class TrackingComponent {
  trackingForm: FormGroup;
  trackingHistory: TrackingEntry[] = [];
  loading = false;
  searched = false;
  searchedTrackingNumber = '';

  constructor(
    private fb: FormBuilder,
    private parcelService: ParcelService,
    private snackBar: MatSnackBar
  ) {
    this.trackingForm = this.fb.group({
      trackingNumber: ['', Validators.required]
    });
  }

  onTrack() {
    if (this.trackingForm.valid) {
      this.loading = true;
      this.searched = false;
      const trackingNumber = this.trackingForm.get('trackingNumber')?.value;
      this.searchedTrackingNumber = trackingNumber;

      this.parcelService.trackParcel(trackingNumber).subscribe({
        next: (history) => {
          this.trackingHistory = history.sort((a, b) => 
            new Date(b.timestamp).getTime() - new Date(a.timestamp).getTime()
          );
          this.loading = false;
          this.searched = true;
        },
        error: (error) => {
          this.loading = false;
          this.searched = true;
          this.trackingHistory = [];
          this.snackBar.open('Error tracking parcel. Please try again.', 'Close', { duration: 5000 });
          console.error('Tracking error:', error);
        }
      });
    }
  }

  getStepState(entry: TrackingEntry): string {
    return entry.status.toLowerCase().replace('_', '-');
  }
}