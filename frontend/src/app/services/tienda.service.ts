import { Injectable, signal, computed } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Producto, ItemCarrito } from '../models/producto.model';
import { Orden, CrearOrdenRequest } from '../models/orden.model';

@Injectable({
  providedIn: 'root'
})
export class TiendaService {
  private apiUrl = 'http://localhost:8080/api';

  // Estado reactivo del carrito de compras
  private carritoSignal = signal<ItemCarrito[]>([]);
  public carrito = computed(() => this.carritoSignal());
  public cantidadItemsCarrito = computed(() =>
    this.carritoSignal().reduce((acc, item) => acc + item.cantidad, 0)
  );
  public totalCarrito = computed(() =>
    this.carritoSignal().reduce((acc, item) => acc + (item.producto.precio * item.cantidad), 0)
  );

  constructor(private http: HttpClient) {}

  // Catálogo de Productos
  getProductos(): Observable<Producto[]> {
    return this.http.get<Producto[]>(`${this.apiUrl}/productos`);
  }

  getProducto(id: number): Observable<Producto> {
    return this.http.get<Producto>(`${this.apiUrl}/productos/${id}`);
  }

  /**
   * Búsqueda vulnerable a SQLi en el Backend
   */
  buscarProductos(termino: string): Observable<Producto[]> {
    return this.http.get<Producto[]>(`${this.apiUrl}/productos/buscar?termino=${encodeURIComponent(termino)}`);
  }

  // Métodos del Carrito
  agregarAlCarrito(producto: Producto, cantidad: number = 1): void {
    const actuales = [...this.carritoSignal()];
    const index = actuales.findIndex(i => i.producto.id === producto.id);
    if (index > -1) {
      actuales[index].cantidad += cantidad;
    } else {
      actuales.push({ producto, cantidad });
    }
    this.carritoSignal.set(actuales);
  }

  removerDelCarrito(productoId: number): void {
    const filtrados = this.carritoSignal().filter(i => i.producto.id !== productoId);
    this.carritoSignal.set(filtrados);
  }

  limpiarCarrito(): void {
    this.carritoSignal.set([]);
  }

  // Órdenes de Compra
  crearOrden(request: CrearOrdenRequest): Observable<Orden> {
    return this.http.post<Orden>(`${this.apiUrl}/ordenes`, request);
  }

  getOrdenes(usuarioId?: number): Observable<Orden[]> {
    const url = usuarioId ? `${this.apiUrl}/ordenes?usuarioId=${usuarioId}` : `${this.apiUrl}/ordenes`;
    return this.http.get<Orden[]>(url);
  }

  /**
   * Consulta vulnerable a IDOR (Broken Object Level Authorization)
   */
  getOrdenPorId(id: number): Observable<Orden> {
    return this.http.get<Orden>(`${this.apiUrl}/ordenes/${id}`);
  }
}
