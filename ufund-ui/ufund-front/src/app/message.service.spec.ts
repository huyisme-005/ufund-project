import { TestBed } from '@angular/core/testing';

import { MessageService } from './message.service';
import { AppModule } from './app.module';
import { HttpClientModule } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';

describe('MessageService', () => {
  let service: MessageService;

  beforeEach(() => {
    imports: [ AppModule, HttpClientModule ]
        TestBed.configureTestingModule({
          imports: [HttpClientTestingModule], 
          providers: [MessageService]
        });
    service = TestBed.inject(MessageService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
