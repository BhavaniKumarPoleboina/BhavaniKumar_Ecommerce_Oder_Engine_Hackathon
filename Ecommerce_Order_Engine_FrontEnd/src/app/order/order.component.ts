import { Component } from '@angular/core';
import { OrderService } from '../services/order.service';

@Component({
  selector: 'app-order',
  template: `
    <h2>Order</h2>
    <button (click)="place()">Place Order</button>
  `
})
export class OrderComponent {
  constructor(private service: OrderService) {}

  place() {
    this.service.placeOrder('USER1').subscribe();
  }
}
