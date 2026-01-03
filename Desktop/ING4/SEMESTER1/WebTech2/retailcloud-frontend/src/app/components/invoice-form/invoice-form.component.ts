import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { InvoiceService, Invoice, InvoiceResponse } from '../../services/invoice.service';

@Component({
  selector: 'app-invoice-form',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './invoice-form.component.html',
  styleUrls: ['./invoice-form.component.css']
})
export class InvoiceFormComponent {
  amount: number = 0;
  isLoyalCustomer: boolean = false;
  response: InvoiceResponse | null = null;
  loading: boolean = false;
  error: string | null = null;

  constructor(private invoiceService: InvoiceService) {}

  calculateInvoice(): void {
    if (this.amount <= 0) {
      this.error = 'Amount must be greater than 0';
      return;
    }

    this.loading = true;
    this.error = null;
    this.response = null;

    const invoice: Invoice = {
      amount: this.amount,
      isLoyalCustomer: this.isLoyalCustomer
    };

    this.invoiceService.createInvoice(invoice).subscribe({
      next: (data) => {
        this.response = data;
        this.loading = false;
      },
      error: (err) => {
        this.error = 'Failed to connect to backend. Make sure API is running on http://localhost:8080';
        this.loading = false;
      }
    });
  }

  reset(): void {
    this.amount = 0;
    this.isLoyalCustomer = false;
    this.response = null;
    this.error = null;
  }

  formatCurrency(value: number): string {
    return new Intl.NumberFormat('fr-FR', {
      style: 'currency',
      currency: 'XAF',
      minimumFractionDigits: 0
    }).format(value);
  }
}