import { TestBed } from '@angular/core/testing';

import { NeedService } from './need.service';
import { AppModule } from './app.module';
import { HttpClientModule } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';

describe('NeedService', () => {
  let service: NeedService;
  
  beforeEach(() => {
    imports: [ AppModule, HttpClientModule ]
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule], 
      providers: [NeedService]
    });
    service = TestBed.inject(NeedService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });

});
