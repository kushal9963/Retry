import { ParcelStatus } from './parcel.model';

export interface TrackingEntry {
  id: number;
  status: ParcelStatus;
  description: string;
  location?: string;
  timestamp: Date;
  updatedBy: string;
}