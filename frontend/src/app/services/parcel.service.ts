import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Parcel, ParcelRequest } from '../models/parcel.model';
import { TrackingEntry } from '../models/tracking.model';
import { environment } from '../../environments/environment';
import { AuthService } from './auth.service';

@Injectable({
  providedIn: 'root'
})
export class ParcelService {

  constructor(
    private http: HttpClient,
    private authService: AuthService
  ) {}

  private getHeaders(): HttpHeaders {
    const token = this.authService.getToken();
    return new HttpHeaders({
      'Authorization': `Bearer ${token}`
    });
  }

  createParcel(parcelData: ParcelRequest): Observable<Parcel> {
    return this.http.post<Parcel>(`${environment.apiUrl}/parcels`, parcelData, {
      headers: this.getHeaders()
    });
  }

  getUserParcels(): Observable<Parcel[]> {
    return this.http.get<Parcel[]>(`${environment.apiUrl}/parcels/my-parcels`, {
      headers: this.getHeaders()
    });
  }

  getUserParcelsPaginated(page: number = 0, size: number = 10, sortBy: string = 'createdAt', sortDir: string = 'desc'): Observable<any> {
    const params = new HttpParams()
      .set('page', page.toString())
      .set('size', size.toString())
      .set('sortBy', sortBy)
      .set('sortDir', sortDir);

    return this.http.get<any>(`${environment.apiUrl}/parcels/my-parcels/paginated`, {
      headers: this.getHeaders(),
      params
    });
  }

  getParcelByTrackingNumber(trackingNumber: string): Observable<Parcel> {
    return this.http.get<Parcel>(`${environment.apiUrl}/parcels/${trackingNumber}`, {
      headers: this.getHeaders()
    });
  }

  trackParcel(trackingNumber: string): Observable<TrackingEntry[]> {
    return this.http.get<TrackingEntry[]>(`${environment.apiUrl}/tracking/public/${trackingNumber}`);
  }

  trackParcelAuthenticated(trackingNumber: string): Observable<TrackingEntry[]> {
    return this.http.get<TrackingEntry[]>(`${environment.apiUrl}/tracking/${trackingNumber}`, {
      headers: this.getHeaders()
    });
  }

  // Admin/Staff methods
  getAllParcels(page: number = 0, size: number = 10, sortBy: string = 'createdAt', sortDir: string = 'desc'): Observable<any> {
    const params = new HttpParams()
      .set('page', page.toString())
      .set('size', size.toString())
      .set('sortBy', sortBy)
      .set('sortDir', sortDir);

    return this.http.get<any>(`${environment.apiUrl}/parcels/admin/all`, {
      headers: this.getHeaders(),
      params
    });
  }

  getParcelsByStatus(status: string, page: number = 0, size: number = 10): Observable<any> {
    const params = new HttpParams()
      .set('page', page.toString())
      .set('size', size.toString());

    return this.http.get<any>(`${environment.apiUrl}/parcels/admin/status/${status}`, {
      headers: this.getHeaders(),
      params
    });
  }

  searchParcels(searchTerm: string, page: number = 0, size: number = 10): Observable<any> {
    const params = new HttpParams()
      .set('searchTerm', searchTerm)
      .set('page', page.toString())
      .set('size', size.toString());

    return this.http.get<any>(`${environment.apiUrl}/parcels/admin/search`, {
      headers: this.getHeaders(),
      params
    });
  }

  updateParcelStatus(trackingNumber: string, status: string, description: string, location?: string): Observable<Parcel> {
    let params = new HttpParams()
      .set('status', status)
      .set('description', description);
    
    if (location) {
      params = params.set('location', location);
    }

    return this.http.put<Parcel>(`${environment.apiUrl}/parcels/staff/${trackingNumber}/status`, null, {
      headers: this.getHeaders(),
      params
    });
  }

  getAdminStats(): Observable<any> {
    return this.http.get<any>(`${environment.apiUrl}/admin/dashboard/stats`, {
      headers: this.getHeaders()
    });
  }
}