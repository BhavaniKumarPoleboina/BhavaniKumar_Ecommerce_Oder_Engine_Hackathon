import { Component, OnInit } from '@angular/core';
import { ProductService } from '../services/product.service';

@Component({
  selector: 'app-product',
  template: `
    <h2>Products</h2>
    <button (click)="load()">Load Products</button>
    <ul>
      <li *ngFor="let p of products">
        {{p.name}} - {{p.price}}
      </li>
    </ul>
  `
})
export class ProductComponent implements OnInit {
  products: any[] = [];

  constructor(private service: ProductService) {}

  ngOnInit() {}

  load() {
    this.service.getProducts().subscribe(res => this.products = res);
  }
}
