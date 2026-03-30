import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({ providedIn: 'root' })
export class CartService {
  api = 'http://localhost:8080/cart';

  constructor(private http: HttpClient) {}

  addToCart(data: any) {
    return this.http.post(this.api + '/add', data);
  }

  getCart(userId: string) {
    return this.http.get(this.api + '/' + userId);
  }
}
