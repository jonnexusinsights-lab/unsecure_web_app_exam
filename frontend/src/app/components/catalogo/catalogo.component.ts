import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';
import { TiendaService } from '../../services/tienda.service';
import { Producto } from '../../models/producto.model';

@Component({
  selector: 'app-catalogo',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './catalogo.component.html'
})
export class CatalogoComponent implements OnInit {
  productos: Producto[] = [];
  terminoBusqueda = '';
  cargando = false;
  mensajeExito = '';
  mensajeError = '';

  constructor(public tiendaService: TiendaService) {}

  ngOnInit(): void {
    this.cargarCatalogo();
  }

  cargarCatalogo(): void {
    this.cargando = true;
    this.tiendaService.getProductos().subscribe({
      next: (res) => {
        this.productos = res;
        this.cargando = false;
      },
      error: (err) => {
        this.cargando = false;
        this.mensajeError = 'Error al cargar catálogo de productos.';
      }
    });
  }

  buscar(): void {
    this.cargando = true;
    this.mensajeError = '';
    this.tiendaService.buscarProductos(this.terminoBusqueda).subscribe({
      next: (res) => {
        this.productos = res;
        this.cargando = false;
      },
      error: (err) => {
        this.cargando = false;
        // Muestra el stacktrace o error si el backend explota con error SQL
        this.mensajeError = err.error?.message || err.error?.detail || 'Error en consulta SQL ejecutada por el backend.';
      }
    });
  }

  limpiarFiltro(): void {
    this.terminoBusqueda = '';
    this.cargarCatalogo();
  }

  agregarAlCarrito(producto: Producto): void {
    this.tiendaService.agregarAlCarrito(producto, 1);
    this.mensajeExito = `¡"${producto.nombre}" agregado al carrito!`;
    setTimeout(() => {
      this.mensajeExito = '';
    }, 3000);
  }

  aplicarVectorSqli(vector: string): void {
    this.terminoBusqueda = vector;
    this.buscar();
  }
}
