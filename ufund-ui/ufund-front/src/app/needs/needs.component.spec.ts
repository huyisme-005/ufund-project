import { ComponentFixture, TestBed } from '@angular/core/testing';

import { NeedsComponent } from './needs.component';
import { AppModule } from '../app.module';
import { NeedService } from '../need.service';
import { Need } from '../Need';
import { mock } from 'node:test';
import { ImportsNotUsedAsValues } from 'typescript';

describe('NeedsComponent', () => {
  let component: NeedsComponent;
  let fixture: ComponentFixture<NeedsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ AppModule ],
      declarations: [NeedsComponent],
    })
    .compileComponents();
  
    fixture = TestBed.createComponent(NeedsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should get needs', () => {
    
  });
});
