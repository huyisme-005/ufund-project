import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { User } from '../User';

@Injectable({
    providedIn: 'root',
})
export class LoginService {
    private apiUrl = 'http://localhost:8080/users'; // URL to the backend login endpoint
    //private apiCreateUrl = 'http://localhost:8080/users/create'; // URL to the backend create user endpoint

    private currentUser: string = "";

    constructor(private http: HttpClient) {}

    //Login method that accepts username and password
    login(username: string, password: string): Observable<User> {
        return this.http.post<User>(`${this.apiUrl}/login/${username}/${password}`, {})
    }

    /**
     * Returns the user currently logged in, or null if no one is logged in.
     */
    getCurrentUser(): string | null {
        return localStorage.getItem(this.currentUser);
    }

    /**
     * Sets the current user to user.
     * 
     * @param user User to set to.
     */
    setCurrentUser(user: User): void {
        localStorage.setItem(this.currentUser, user.username)
    }
}
