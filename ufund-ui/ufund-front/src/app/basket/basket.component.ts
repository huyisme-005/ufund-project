import { Component, OnInit } from '@angular/core';
import { Need } from '../Need';
import { NeedService } from '../need.service';
import { Observable } from 'rxjs';
import { LoginService } from '../login/login.service';

@Component({
  selector: 'app-basket',
  standalone: false,
  templateUrl: './basket.component.html',
  styleUrl: './basket.component.css'
})
export class BasketComponent {
  basket: Need[] = [];
  private intervalId: any;

  constructor(private needService: NeedService, private loginService: LoginService) {}
  ngOnInit(): void {
    this.getFundingBasket();
  }

  /**
   * Get's the current user's funding basket to be displayed.
   */
  getFundingBasket(): void {
    const currentUser = this.loginService.getCurrentUser();
    if (currentUser) {
      this.needService.getFundingBasket(currentUser).subscribe((needs) => {
        this.basket = needs.map((need) => {
          const quantitySelected = localStorage.getItem(`quantitySelected_${need.id}`);
          return {
            ...need,
            quantitySelected: quantitySelected ? parseInt(quantitySelected, 10) : 1,
          };
        });
      });
    } else {
      console.log('No user is currently logged in.');
    }
  }

  /**
   * Updates the need in the basket when the quantity changes.
   */
  updateNeed(need: Need): void {
    need.quantitySelected = Math.floor(need.quantitySelected); // Ensure quantitySelected is an integer
    localStorage.setItem(`quantitySelected_${need.id}`, need.quantitySelected.toString());
    this.needService.updateNeed(need).subscribe();
  }

  /**
   * Removes the need from the current users funding basket
   * that has this id.
   *
   * @param id The id of the need to be deleted.
   */
  removeNeed(id: number): void {
    const currentUser = this.loginService.getCurrentUser();
    if (currentUser) {
      this.needService.removeNeedFromBasket(currentUser, id)
.subscribe(() => {
        this.basket = this.basket.filter(n => n.id !== id);
      });
    } else {
      console.log('No user is currently logged in.');
    }
  }

  /**
   * Removes all needs from the current users funding basket.
   */
  clearBasket(): void {
    if (confirm("Are you sure you want to clear your basket?\nThis can't be undone.")) {
      const currentUser = this.loginService.getCurrentUser();
      if (currentUser) {
        this.needService.clearBasket(currentUser).subscribe(() => (this.basket = []));
      } else {
        console.log('No user is currently logged in.');
      }
    }
  }

  
  /**
   * Checks out the current user's basket and updates the needs cupboard
   */
  checkout(): void {
    if(confirm("Are you sure you want to checkout?\nThe total cost is $" + this.getTotalCost())) {
      const currentUser = this.loginService.getCurrentUser();
      if (currentUser) {
        for (const need of this.basket) {
          if (need.quantitySelected > need.quantity) {
            alert(`You cannot select more than ${need.quantity} for ${need.name}.`);
            return;
          }
          if(need.quantitySelected < 1) {
            alert(`You cannot select less than 1 for ${need.name}.`);
            return;
          }
          need.quantity -= need.quantitySelected;
          if (need.quantity == 0) {
            need.isFulfilled = true;
          }
          this.needService.updateNeed(need).subscribe();
          this.needService.removeNeedFromBasket(currentUser, need.id).subscribe(() => {
            this.basket = this.basket.filter(n => n.id !== need.id);
          });
        }
      } else {
        console.log('No user is currently logged in.');
      }
    }
  }

  /**
   * Calculates the total cost of the basket.
   */
  getTotalCost(): number {
    return this.basket.reduce((total, need) => total + (need.cost * need.quantitySelected), 0);
  }

  /**
   * Decrements the quantity of the need in the basket.
   * @param need The need to decrement the quantity of.
   */
  decrementQuantity(need: any):void{
    if (need.quantitySelected > 1){
      need.quantitySelected--;
      this.updateNeed(need);
    }
  }
  
  /**
   * Increments the quantity of the need in the basket.
   * @param need The need to increment the quantity of.
   */
  incrementQuantity(need: any): void{
    if (need.quantitySelected < need.quantity){
      need.quantitySelected++;
      this.updateNeed(need);
    }
  }

  /**
   * Starts decrementing the quantity of the need in the basket. For button hold functionality.
   * @param need The need to start decrementing the quantity of.
   */
  startDecrement(need: any): void {
    this.decrementQuantity(need);
    this.intervalId = setInterval(() => this.decrementQuantity(need), 250);
  }

  /**
   * Starts incrementing the quantity of the need in the basket. For button hold functionality.
   * @param need The need to start incrementing the quantity of.
   */
  startIncrement(need: any): void {
    this.incrementQuantity(need);
    this.intervalId = setInterval(() => this.incrementQuantity(need), 250);
  }

  /**
   * Stops the decrementing of the quantity of the need in the basket. For button hold functionality.
   */
  stopChange(): void {
    clearInterval(this.intervalId);
  }
}
