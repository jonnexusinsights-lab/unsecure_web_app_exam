import { Injectable, signal, computed } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, tap } from 'rxjs';
import { LoginRequest, LoginResponse } from '../models/auth.model';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private apiUrl = 'http://localhost:8080/api/auth';
  private currentUserSignal = signal<LoginResponse | null>(null);

  public currentUser = computed(() => this.currentUserSignal());
  public isAuthenticated = computed(() => !!this.currentUserSignal());

  constructor(private http: HttpClient) {
    this.cargarSesionAlmacenada();
  }

  login(credentials: LoginRequest): Observable<LoginResponse> {
    return this.http.post<LoginResponse>(`${this.apiUrl}/login`, credentials).pipe(
      tap(res => {
        // Almacenamiento en localStorage (vulnerable a robo vía XSS)
        localStorage.setItem('insecure_shop_token', res.token);
        localStorage.setItem('insecure_shop_user', JSON.stringify(res));
        this.currentUserSignal.set(res);
      })
    );
  }

  logout(): void {
    localStorage.removeItem('insecure_shop_token');
    localStorage.removeItem('insecure_shop_user');
    this.currentUserSignal.set(null);
  }

  getToken(): string | null {
    return localStorage.getItem('insecure_shop_token');
  }

  private cargarSesionAlmacenada(): void {
    const userJson = localStorage.getItem('insecure_shop_user');
    if (userJson) {
      try {
        const user = JSON.parse(userJson) as LoginResponse;
        this.currentUserSignal.set(user);
      } catch (e) {
        this.logout();
      }
    }
  }
}
