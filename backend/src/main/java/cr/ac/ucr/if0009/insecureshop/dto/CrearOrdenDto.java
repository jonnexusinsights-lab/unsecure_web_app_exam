package cr.ac.ucr.if0009.insecureshop.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class CrearOrdenDto {

    @NotNull(message = "El usuarioId es obligatorio")
    private Long usuarioId;

    @NotBlank(message = "La direccion de entrega es obligatoria")
    private String direccionEntrega;

    private String notasEntrega;

    @NotEmpty(message = "La orden debe contener al menos un producto")
    private List<ItemPedidoDto> items;

    public CrearOrdenDto() {}

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public String getDireccionEntrega() { return direccionEntrega; }
    public void setDireccionEntrega(String direccionEntrega) { this.direccionEntrega = direccionEntrega; }

    public String getNotasEntrega() { return notasEntrega; }
    public void setNotasEntrega(String notasEntrega) { this.notasEntrega = notasEntrega; }

    public List<ItemPedidoDto> getItems() { return items; }
    public void setItems(List<ItemPedidoDto> items) { this.items = items; }

    public static class ItemPedidoDto {
        private Long productoId;
        private Integer cantidad;

        public ItemPedidoDto() {}

        public Long getProductoId() { return productoId; }
        public void setProductoId(Long productoId) { this.productoId = productoId; }

        public Integer getCantidad() { return cantidad; }
        public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
    }
}
