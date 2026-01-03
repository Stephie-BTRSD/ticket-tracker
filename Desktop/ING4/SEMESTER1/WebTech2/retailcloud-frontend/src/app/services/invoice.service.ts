import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Invoice {
  amount: number;
  isLoyalCustomer: boolean;
}

export interface InvoiceResponse {
  originalAmount: number;
  vatAmount: number;
  discountAmount: number;
  totalAmount: number;
  freeShipping: boolean;
  message: string;
}

@Injectable({
  providedIn: 'root'
})
export class InvoiceService {
  private apiUrl = 'http://localhost:8080/api/v1/invoice';

  constructor(private http: HttpClient) { }

  createInvoice(invoice: Invoice): Observable<InvoiceResponse> {
    return this.http.post<InvoiceResponse>(`${this.apiUrl}/create`, invoice);
  }
}