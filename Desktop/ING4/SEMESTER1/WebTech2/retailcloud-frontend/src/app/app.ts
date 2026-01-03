import { Component } from '@angular/core';
import { InvoiceFormComponent } from './components/invoice-form/invoice-form.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [InvoiceFormComponent],
  templateUrl: './app.html',
  styleUrls: ['./app.css']
})
export class App {
  title = 'retailcloud-frontend';
}