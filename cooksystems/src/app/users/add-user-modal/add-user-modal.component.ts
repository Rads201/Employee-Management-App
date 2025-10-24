import { Component, Inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MatDialogRef, MatDialogModule, MAT_DIALOG_DATA } from '@angular/material/dialog';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatSelectModule } from '@angular/material/select';
import { UserService } from '../../services/user.service';
import { UserRequestDto } from '../../services/announcement.service';

interface DialogData {
  companyId: number;
}

@Component({
  selector: 'app-add-user-modal',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    MatDialogModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule,
    MatSelectModule
  ],
  templateUrl: './add-user-modal.component.html',
})
export class AddUserModalComponent {
  firstName: string = '';
  lastName: string = '';
  email: string = '';
  phone: string = '';
  password: string = '';
  confirmPassword: string = '';
  isAdmin: boolean = false;
  errorMessage: string = '';
  isSubmitting: boolean = false;

  constructor(
    private dialogRef: MatDialogRef<AddUserModalComponent>,
    private userService: UserService,
    @Inject(MAT_DIALOG_DATA) public data: DialogData
  ) {}

  onSubmit(): void {
    this.errorMessage = '';

    // Validation
    if (!this.firstName || !this.lastName || !this.email || !this.phone || !this.password || !this.confirmPassword) {
      this.errorMessage = 'Please fill in all fields.';
      return;
    }

    if (this.password !== this.confirmPassword) {
      this.errorMessage = 'Passwords do not match.';
      return;
    }

    this.isSubmitting = true;

    const newUser: UserRequestDto = {
      credentials: {
        username: this.email,
        password: this.password
      },
      profile: {
        first: this.firstName,
        last: this.lastName,
        phone: this.phone
      },
      userState: {
        active: true,
        admin: this.isAdmin,
        status: 'PENDING'
      }
    };

    this.userService.createUser(newUser).subscribe({
      next: (user) => {
        this.isSubmitting = false;
        this.dialogRef.close(true);
      },
      error: (error) => {
        console.error('Failed to create user:', error);
        this.errorMessage = 'Failed to create user. Please try again.';
        this.isSubmitting = false;
      }
    });
  }

  onClose(): void {
    this.dialogRef.close(false);
  }
}
