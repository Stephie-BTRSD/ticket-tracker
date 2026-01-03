import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { FarmerService, Farmer } from '../../services/farmer.service';

@Component({
  selector: 'app-farmer-form',
  templateUrl: './farmer-form.component.html',
  styleUrls: ['./farmer-form.component.css']
})
export class FarmerFormComponent implements OnInit {
  farmerForm: FormGroup;
  isEditMode: boolean = false;
  farmerId: number | null = null;
  loading: boolean = false;
  errorMessage: string = '';

  languages = ['English', 'French', 'Fulfulde', 'Ewondo', 'Duala'];

  constructor(
    private fb: FormBuilder,
    private farmerService: FarmerService,
    private router: Router,
    private route: ActivatedRoute
  ) {
    this.farmerForm = this.fb.group({
      fullName: ['', Validators.required],
      phoneNumber: ['', [Validators.required, Validators.pattern(/^[0-9]{9,}$/)]],
      location: ['', Validators.required],
      language: ['English', Validators.required]
    });
  }

  ngOnInit(): void {
    this.route.params.subscribe(params => {
      if (params['id']) {
        this.isEditMode = true;
        this.farmerId = +params['id'];
        this.loadFarmer(this.farmerId);
      }
    });
  }

  loadFarmer(id: number): void {
    this.loading = true;
    this.farmerService.getFarmerById(id).subscribe({
      next: (farmer) => {
        this.farmerForm.patchValue({
          fullName: farmer.fullName,
          phoneNumber: farmer.phoneNumber,
          location: farmer.location,
          language: farmer.language
        });
        this.loading = false;
      },
      error: (error) => {
        this.errorMessage = 'Failed to load farmer details';
        this.loading = false;
        console.error('Error loading farmer:', error);
      }
    });
  }

  onSubmit(): void {
    if (this.farmerForm.valid) {
      this.loading = true;
      this.errorMessage = '';

      const farmerData: Farmer = this.farmerForm.value;

      if (this.isEditMode && this.farmerId) {
        this.farmerService.updateFarmer(this.farmerId, farmerData).subscribe({
          next: () => {
            this.loading = false;
            this.router.navigate(['/dashboard/farmers']);
          },
          error: (error) => {
            this.loading = false;
            this.errorMessage = 'Failed to update farmer';
            console.error('Error updating farmer:', error);
          }
        });
      } else {
        this.farmerService.createFarmer(farmerData).subscribe({
          next: () => {
            this.loading = false;
            this.router.navigate(['/dashboard/farmers']);
          },
          error: (error) => {
            this.loading = false;
            this.errorMessage = 'Failed to create farmer';
            console.error('Error creating farmer:', error);
          }
        });
      }
    }
  }

  cancel(): void {
    this.router.navigate(['/dashboard/farmers']);
  }
}
