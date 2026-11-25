export interface ItemOrden {
  id: number;
  productoId: number;
  codigoProducto?: string;
  nombreProducto: string;
  cantidad: number;
  precioUnitario: number;
  subtotal: number;
}

export interface Orden {
  id: number;
  numeroOrden: string;
  usuarioId: number;
  clienteUsername: string;
  clienteNombre: string;
  total: number;
  fechaHora: string;
  estado: string;
  direccionEntrega: string;
  notasEntrega?: string;
  notasEntregaHtml?: string;
  items: ItemOrden[];
}

export interface ItemPedido {
  productoId: number;
  cantidad: number;
}

export interface CrearOrdenRequest {
  usuarioId: number;
  direccionEntrega: string;
  notasEntrega: string;
  items: ItemPedido[];
}
