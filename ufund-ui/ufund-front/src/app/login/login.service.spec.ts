import { TestBed } from '@angular/core/testing';

import { LoginService } from './login.service';
import { AppModule } from '../app.module';
import { HttpClientModule } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { User } from '../User';

describe('LoginService', () => {
  let service: LoginService;
  
  beforeEach(() => {
    imports: [ AppModule, HttpClientModule ]
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule], 
      providers: [ LoginService]
    });
    service = TestBed.inject(LoginService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });

  it('Should properly set and get User', () => {
    const user: User = {username: "alice", password: "aliceinwonderland", isManager: true, fundingBasket: []} as User;
    expect(service).toBeTruthy();
  });

});