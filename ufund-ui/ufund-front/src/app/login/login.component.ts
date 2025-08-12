import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { LoginService } from './login.service';
import { User } from '../User';

@Component({
    selector: 'app-login',
    standalone: false,
    templateUrl: './login.component.html',
    styleUrls: ['./login.component.css']
})

export class LoginComponent {
    username: string = '';
    password: string = '';
    error: String = ''; 
    message: String = '';
    isManager: boolean = false;

    constructor(private loginService: LoginService, private router: Router) {}

    /**
     * Attempts to login with the username in the input field, displays message
     * if unsucessful but routes to website if sucessful.
     */
    onSubmit(): void {
      if (!this.username || !this.password) {
        console.log('Please enter both username and password');
      }
      this.loginService.login(this.username, this.password).subscribe(
        (currentUser: User) => {
          console.log('Login Successful', currentUser);
          this.loginService.setCurrentUser(currentUser);
          localStorage.setItem('username', this.username);

          if(currentUser.isManager) {
            this.isManager = true;
            this.router.navigate(['/manager']);
          } else {
            this.router.navigate(['/helper']);
          }
        },
        (error) => {
          console.error('Login Unsuccessful', error);
          this.error = 'Login Unsuccessful';
        }
      )
    }

    onCreate(): void {
      this.router.navigate(['/create']);
    }
}