import { Component, OnInit } from '@angular/core';
import { Need } from '../Need';
import { NeedService } from '../need.service';
import { NgForm } from '@angular/forms';


@Component({
   
  selector: 'app-needs',
  standalone: false,
  templateUrl: './needs.component.html',
  styleUrls: ['./needs.component.css']
})
export class NeedsComponent implements OnInit {
  needs: Need[] = [];
  filteredNeeds: Need[] = [];
  editingNeed: any = null;
  tempEditingNeed: any = null;  // Temporary variable to store edits
  sortByValue: String = "name";
  
  constructor(private needService: NeedService) {}
  ngOnInit(): void {
    this.getNeeds();
  }

  /**
   * Get's all the needs.
   */
  getNeeds(): void {
    this.needService.getNeeds()
        .subscribe(needs => {this.needs = needs;
           this.filteredNeeds = needs; // Initialize filteredNeeds with all needs
           this.sortNeedsDefault();
        });
        
  }

  /**
   * Update the following need's values
   *
   * @param need - Contains the id of the need to change and
   *              the values to change to.
   */
  update(need: Need): void {
    if (!need) { return; }
    this.needService.updateNeed(need)
      .subscribe((updatedNeed: Need) => {
        const index = this.needs.findIndex(n => n.id === updatedNeed.id);
        if (index !== -1) {
          this.needs[index] = updatedNeed;
          this.filteredNeeds = [...this.needs]; // Update filtered list
        }
      });
  }

  /**
   * Creates a new need
   *
   * @param need - The name of the need to be created
   * @param priority - The priority of the need to be created
   * @param cost - The cost of the need to be created
   * @param quantity - The quantity of the need to be created
   */
  add(name: string, priority: string, cost: string, quantity: string): void {
    name = name.trim();
    priority = priority.trim();
    cost = cost.trim();
    quantity = quantity.trim();
    if (!name) { return; }
    if (!priority) { return; }
    if (!cost) { return; }
    if (!quantity) { return; }
    let priorityNum: number = parseInt(priority);
    let costNum: number = parseInt(cost);

    let quantityNum: number = parseInt(quantity);
    let need: Need = { id: 0, name: name, priority: priorityNum, cost: costNum, quantity: quantityNum, quantitySelected: 1,isFulfilled: false };

    this.needService.addNeed(need)
      .subscribe(need => {
        if (need) {
          this.needs.push(need);
          this.filteredNeeds = [...this.needs]; // Update filtered list
        }
      });
  }

  /**
   * Deletes a need.
   * 
   * @param need - Need to be deleted.
   */
  deleteNeed(need: Need): void {
    if (confirm("Are you sure you want to delete this need?\nThis can't be undone.")) {
      this.needs = this.needs.filter(n => n !== need);
      this.filteredNeeds = this.filteredNeeds.filter(n => n !== need); // Update filtered list
      this.needService.deleteNeed(need.id).subscribe();
    }
  }

  /**
   * @brief the function to search the needs based on the term.
   * @param term the term to search the needs.
   */
  searchNeeds(term: string): void {
    term = term.trim().toLowerCase();
    if (!term) {
      this.filteredNeeds = this.needs;
      return;
    }
    this.filteredNeeds = this.needs.filter(need => need.name.toLowerCase().includes(term));
    this.sortNeedsDefault()
  }

  /**
   * @brief the function to sort the list of needs based
   * @param attribute the attribute to sort the list.
   */
  sortNeeds(event: Event): void {
    const selectElement = event.target as HTMLSelectElement;
    const attribute = selectElement.value;
    this.sortByValue = attribute;
    this.filteredNeeds.sort((a, b) => {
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
    this.filteredNeeds.sort((a, b) => {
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

  /**
   * @brief set the need's priority.
   * @param need 
   */
  setPriority(need: Need): void {
    const newPriority = prompt('Enter new priority:', need.priority.toString());
    if (newPriority !== null) {
      need.priority = parseInt(newPriority, 10);
      
    }
  }

  /**
   * When you click the Update Need button, it opens more space to update it
   * @param need - The need to be updated
   */
  expandSpace(need: Need): void {
    // Toggle the current editing need
    if (this.editingNeed == need) {
      this.editingNeed = null; // If it's already selected, collapse it
      this.tempEditingNeed = null;
    } else {
      this.editingNeed = need; // Set the selected need as editingNeed
      this.tempEditingNeed = {...need};
    }
  }

  onSubmit(form: NgForm): void {
    if (form.valid) {
      this.editingNeed = {...this.tempEditingNeed};
      this.update(this.editingNeed); // Proceed with the update logic
    } else {
      console.log('Form is invalid');
    }
  }
}
