import { Component } from '@angular/core';

@Component({
  selector: 'app-root',
  template: `
    <h1>E-Commerce System</h1>
    <app-product></app-product>
    <app-cart></app-cart>
    <app-order></app-order>
  `
})
export class AppComponent {}
