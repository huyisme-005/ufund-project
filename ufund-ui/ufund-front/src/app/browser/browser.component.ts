import { Component, OnInit } from '@angular/core';
import { Need } from '../Need';
import { NeedService } from '../need.service';
import { debounceTime, distinctUntilChanged, switchMap, Observable, Subject } from 'rxjs';
import { LoginService } from '../login/login.service';
import { waitForAsync } from '@angular/core/testing';

@Component({
  selector: 'app-browser',
  standalone: false,
  templateUrl: './browser.component.html',
  styleUrl: './browser.component.css'
})
export class BrowserComponent implements OnInit {
  needs$!: Observable<Need[]>;
  private searchTerms = new Subject<string>();
  sortedNeeds: Need[] = [];//list of needs sorted by attribute
  sortByValue: String = "name";
  
  constructor(private needService: NeedService, private loginService: LoginService) {}

  /**
   * Finds all needs containing a certain term.
   * 
   * @param term  The term being searched for in needs.
   */
  search(term: string): void {
    this.searchTerms.next(term);
  }

  /**
   * Initializes needs$ to Map with searchTerms and initializes needs$
   * to show all needs.
   */
  ngOnInit(): void {
    this.needs$ = this.searchTerms.pipe(
          // wait 300ms after each keystroke before considering the term
          debounceTime(300),
    
          // ignore new term if same as previous term
          distinctUntilChanged(),
    
          // switch to new search observable each time the term changes
          switchMap((term: string) => this.needService.searchNeeds(term)),
        );

    this.needs$.subscribe(needs => {
      this.sortedNeeds = needs.filter(need => !need.isFulfilled);
      this.sortNeedsDefault()
    });

    setTimeout(() => {
      this.search("");
      this.sortNeedsDefault()
    }, 300);
  }

  /**
   * Adds a need to the current user's funding basket.
   * 
   * @param need Need to be added to funding basket
   */
  addNeed(need: Need): void {
    const currentUser = this.loginService.getCurrentUser();
    if (currentUser) {
      this.needService.getFundingBasket(currentUser).subscribe((basket) => {
        const existingNeed = basket.find((n) => n.id === need.id);
        if (existingNeed) {
          const quantitySelected = localStorage.getItem(`quantitySelected_${existingNeed.id}`);
          if (quantitySelected) {
            existingNeed.quantitySelected = parseInt(quantitySelected, 10) + 1;
          } else {
            existingNeed.quantitySelected = 1;
          }
          if (existingNeed.quantitySelected > need.quantity) {
            existingNeed.quantitySelected = need.quantity;
          }
          if (existingNeed.quantitySelected < 1) {
            existingNeed.quantitySelected = 1;
          }

          localStorage.setItem(`quantitySelected_${existingNeed.id}`, existingNeed.quantitySelected.toString());
          console.log('Need quantity updated in basket');
        } else {
          need.quantitySelected = 1;
          localStorage.setItem(`quantitySelected_${need.id}`, need.quantitySelected.toString());
          this.needService.addNeedFunding(need, currentUser).subscribe(() => {
            console.log('Need added to basket');
          });
        }
      });
    } else {
      console.log('No user is currently logged in.');
    }
  }

  /**
   * @brief the function to sort the list of needs based
   * @param attribute the attribute to sort the list.
   */
  sortNeeds(event: Event): void {
    const selectElement = event.target as HTMLSelectElement;
    
    const attribute = selectElement.value;
    this.sortByValue = attribute;
    this.sortedNeeds.sort((a, b) => {
      const keyA = a[attribute as keyof Need];
      const keyB = b[attribute as keyof Need];
  
      if (keyA < keyB) {
        return -1;
      }
      if (keyA > keyB) {
        return 1;
      }
      return 0;
    });
  }

  sortNeedsDefault(): void {
    const attribute = this.sortByValue;
    this.sortedNeeds.sort((a, b) => {
      const keyA = a[attribute as keyof Need];
      const keyB = b[attribute as keyof Need];
  
      if (keyA < keyB) {
        return -1;
      }
      if (keyA > keyB) {
        return 1;
      }
      return 0;
    });
  }

  
}
