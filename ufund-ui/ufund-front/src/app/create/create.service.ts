import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { User } from '../User';
import { Router } from '@angular/router';

@Injectable({
  providedIn: 'root', // Ensures that the service is available app-wide
})
export class CreateService {
    private apiUrl = 'http://localhost:8080/users'; // URL to the backend login endpoint

  constructor(private http: HttpClient, private router: Router) {}

    /**
     * Creates a helper user and returns an observable of the user
     * 
     * @param username: Name of user to be created.
     */
    createUser(username: string, password: string): Observable<User> {
        return this.http.post<User>(`${this.apiUrl}/create/${username}/${password}`, {});
    }
}
