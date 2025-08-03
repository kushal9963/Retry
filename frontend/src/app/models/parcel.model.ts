export interface Parcel {
  id: number;
  trackingNumber: string;
  senderName: string;
  receiverName: string;
  receiverEmail: string;
  receiverPhone?: string;
  pickupLocation: string;
  deliveryLocation: string;
  weight: number;
  length: number;
  width: number;
  height: number;
  description?: string;
  status: ParcelStatus;
  priority: ParcelPriority;
  cost: number;
  createdAt: Date;
  updatedAt: Date;
  pickupDate?: Date;
  deliveryDate?: Date;
  estimatedDelivery: Date;
}

export enum ParcelStatus {
  PENDING = 'PENDING',
  PICKED_UP = 'PICKED_UP',
  IN_TRANSIT = 'IN_TRANSIT',
  OUT_FOR_DELIVERY = 'OUT_FOR_DELIVERY',
  DELIVERED = 'DELIVERED',
  CANCELLED = 'CANCELLED',
  RETURNED = 'RETURNED'
}

export enum ParcelPriority {
  STANDARD = 'STANDARD',
  EXPRESS = 'EXPRESS',
  OVERNIGHT = 'OVERNIGHT'
}

export interface ParcelRequest {
  receiverName: string;
  receiverEmail: string;
  receiverPhone?: string;
  pickupAddress: string;
  pickupCity: string;
  pickupState: string;
  pickupZipCode: string;
  pickupCountry: string;
  deliveryAddress: string;
  deliveryCity: string;
  deliveryState: string;
  deliveryZipCode: string;
  deliveryCountry: string;
  weight: number;
  length: number;
  width: number;
  height: number;
  description?: string;
  priority: ParcelPriority;
}

export interface Location {
  id: number;
  address: string;
  city: string;
  state: string;
  zipCode: string;
  country: string;
  latitude?: number;
  longitude?: number;
}