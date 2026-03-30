import { Component } from '@angular/core';
import { CartService } from '../services/cart.service';

@Component({
  selector: 'app-cart',
  template: `
    <h2>Cart</h2>
    <button (click)="add()">Add Sample Item</button>
  `
})
export class CartComponent {
  constructor(private service: CartService) {}

  add() {
    this.service.addToCart({
      userId: 'USER1',
      productId: 'P1',
      qty: 1
    }).subscribe();
  }
}
