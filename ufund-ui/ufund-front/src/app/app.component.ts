import { Component, OnDestroy, OnInit } from '@angular/core';
import { NavigationEnd, Router } from '@angular/router';
import { Subscription } from 'rxjs';
import { NeedService } from './need.service';
import { LoginService } from './login/login.service';
import { Need } from './Need';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  standalone: false,
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit, OnDestroy {
  title = 'U-Fund';
  showLogoutButton = true;
  private routeSub: Subscription | null = null;
  basket: Need[] = [];

  constructor(private router: Router, private needService: NeedService, private loginService: LoginService ) {}

  ngOnInit() {
    this.routeSub = this.router.events.subscribe((event) => {
      if (event instanceof NavigationEnd) {
        this.showLogoutButton = this.router.url !== '/login' && this.router.url !== '/create';
      }
    });
  }

  logout() {
    history.pushState(null, '', location.href);

    localStorage.removeItem('username');
    window.onpopstate = function() {
      history.go(1);
    };

    this.router.navigate(['/login']);
  }

  ngOnDestroy() {
    // Unsubscribe from route events to avoid memory leaks
    if (this.routeSub) {
      this.routeSub.unsubscribe();
    }
  }
}