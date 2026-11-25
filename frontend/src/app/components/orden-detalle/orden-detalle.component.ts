import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { DomSanitizer, SafeHtml } from '@angular/platform-browser';
import { TiendaService } from '../../services/tienda.service';
import { AuthService } from '../../services/auth.service';
import { Orden } from '../../models/orden.model';

@Component({
  selector: 'app-orden-detalle',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './orden-detalle.component.html'
})
export class OrdenDetalleComponent implements OnInit {
  ordenIdInput: number = 1;
  orden: Orden | null = null;
  notasHtmlSeguro: SafeHtml | null = null;
  cargando = false;
  errorMsg = '';

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private tiendaService: TiendaService,
    public authService: AuthService,
    private sanitizer: DomSanitizer
  ) {}

  ngOnInit(): void {
    this.route.paramMap.subscribe(params => {
      const idParam = params.get('id');
      if (idParam) {
        this.ordenIdInput = Number(idParam);
        this.cargarOrden(this.ordenIdInput);
      } else {
        this.cargarOrden(1);
      }
    });
  }

  consultarId(): void {
    if (this.ordenIdInput) {
      this.router.navigate(['/ordenes', this.ordenIdInput]);
    }
  }

  cargarOrden(id: number): void {
    this.cargando = true;
    this.errorMsg = '';
    this.orden = null;
    this.notasHtmlSeguro = null;

    /**
     * VULNERABILIDAD A01:2021 (IDOR):
     * Se consulta directamente cualquier ID de orden sin verificar
     * si el usuario autenticado es el propietario de la orden.
     */
    this.tiendaService.getOrdenPorId(id).subscribe({
      next: (res) => {
        this.orden = res;
        this.cargando = false;

        /**
         * VULNERABILIDAD A03:2021 (Stored XSS):
         * Se desactiva explícitamente el sanitizador de Angular usando bypassSecurityTrustHtml.
         * Cuando el HTML contiene etiquetas script o img onerror, se ejecutan en el contexto del navegador.
         */
        if (res.notasEntregaHtml) {
          this.notasHtmlSeguro = this.sanitizer.bypassSecurityTrustHtml(res.notasEntregaHtml);
        }
      },
      error: (err) => {
        this.cargando = false;
        this.errorMsg = err.error?.message || err.error?.detail || `Error al recuperar la orden ID ${id} desde el servidor.`;
      }
    });
  }
}
