import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({ providedIn: 'root' })
export class OrderService {
  api = 'http://localhost:8080/orders';

  constructor(private http: HttpClient) {}

  placeOrder(userId: string) {
    return this.http.post(this.api + '/place/' + userId, {});
  }

  getOrders() {
    return this.http.get<any[]>(this.api);
  }
}
