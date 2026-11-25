package cr.ac.ucr.if0009.insecureshop.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrdenDto {

    private Long id;
    private String numeroOrden;
    private Long usuarioId;
    private String clienteUsername;
    private String clienteNombre;
    private BigDecimal total;
    private LocalDateTime fechaHora;
    private String estado;
    private String direccionEntrega;
    private String notasEntrega;
    private String notasEntregaHtml;
    private List<ItemOrdenDto> items;

    public OrdenDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNumeroOrden() { return numeroOrden; }
    public void setNumeroOrden(String numeroOrden) { this.numeroOrden = numeroOrden; }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public String getClienteUsername() { return clienteUsername; }
    public void setClienteUsername(String clienteUsername) { this.clienteUsername = clienteUsername; }

    public String getClienteNombre() { return clienteNombre; }
    public void setClienteNombre(String clienteNombre) { this.clienteNombre = clienteNombre; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getDireccionEntrega() { return direccionEntrega; }
    public void setDireccionEntrega(String direccionEntrega) { this.direccionEntrega = direccionEntrega; }

    public String getNotasEntrega() { return notasEntrega; }
    public void setNotasEntrega(String notasEntrega) { this.notasEntrega = notasEntrega; }

    public String getNotasEntregaHtml() { return notasEntregaHtml; }
    public void setNotasEntregaHtml(String notasEntregaHtml) { this.notasEntregaHtml = notasEntregaHtml; }

    public List<ItemOrdenDto> getItems() { return items; }
    public void setItems(List<ItemOrdenDto> items) { this.items = items; }
}
