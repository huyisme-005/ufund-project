import { Component } from '@angular/core';
import { LoginService } from '../login/login.service';
import { Router } from '@angular/router';
import { User } from '../User';
import { CreateService } from './create.service';
import { PassThrough } from 'stream';

@Component({
  selector: 'app-create',
  standalone: false,
  templateUrl: './create.component.html',
  styleUrl: './create.component.css'
})
export class CreateComponent {
  newPassword: string = '';
  error: String = ''; 
  newUsername: string = '';
  message: String = '';


    constructor(private CreateService: CreateService, private router: Router) {}
        /**
     * Attempts to create a new user, and diplays if the account was
     * created sucessfully.
     */
    onCreateAccount(): void {
      this.CreateService.createUser(this.newUsername, this.newPassword).subscribe(
        (createdUser: User) => {
          console.log('Account Created Successfully', createdUser);
          this.message = 'Account created successfully';
          this.message = '' + this.newUsername + this.newPassword;
          this.router.navigate(['/login'])
        },
        (error) => {
          console.error('Account Creation Unsuccessful', error);
          this.error = 'Account creation failed, Username invalid/already exists';
        }
      );
    }

    onBacktoLogin(): void {
      this.router.navigate(['/login'])
    }
}
