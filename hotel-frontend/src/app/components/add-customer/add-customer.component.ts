import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../../services/api.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-add-customer',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './add-customer.component.html',
  styleUrl: './add-customer.component.css'
})
export class AddCustomerComponent {
  customer = { name: '', email: '', phone: '', address: '' };
  message = '';
  isError = false;

  constructor(private api: ApiService, private router: Router) {}

  onSubmit() {
    this.api.addCustomer(this.customer).subscribe({
      next: (res) => {
        this.message = res.message;
        this.isError = !res.success;
        if (res.success) {
          this.customer = { name: '', email: '', phone: '', address: '' }; // Reset
        }
      },
      error: () => {
        this.message = 'Server Error: Could not connect.';
        this.isError = true;
      }
    });
  }

  goBack() {
    this.router.navigate(['/dashboard']);
  }
}
