import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ApiService {
  // Update to match your Tomcat deployed app context
  private baseUrl = 'http://localhost:8080/HotelBackend/api';

  constructor(private http: HttpClient) { }

  login(credentials: any): Observable<any> {
    return this.http.post(`${this.baseUrl}/login`, credentials);
  }

  getRooms(): Observable<any> {
    return this.http.get(`${this.baseUrl}/rooms`);
  }

  bookRoom(bookingData: any): Observable<any> {
    return this.http.post(`${this.baseUrl}/book`, bookingData);
  }

  addCustomer(customerData: any): Observable<any> {
    return this.http.post(`${this.baseUrl}/customers`, customerData);
  }
}
