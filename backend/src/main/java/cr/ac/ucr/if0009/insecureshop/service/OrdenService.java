package cr.ac.ucr.if0009.insecureshop.service;

import cr.ac.ucr.if0009.insecureshop.dto.CrearOrdenDto;
import cr.ac.ucr.if0009.insecureshop.dto.ItemOrdenDto;
import cr.ac.ucr.if0009.insecureshop.dto.OrdenDto;
import cr.ac.ucr.if0009.insecureshop.model.ItemOrden;
import cr.ac.ucr.if0009.insecureshop.model.Orden;
import cr.ac.ucr.if0009.insecureshop.model.Producto;
import cr.ac.ucr.if0009.insecureshop.model.Usuario;
import cr.ac.ucr.if0009.insecureshop.repository.OrdenRepository;
import cr.ac.ucr.if0009.insecureshop.repository.ProductoRepository;
import cr.ac.ucr.if0009.insecureshop.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class OrdenService {

    private final OrdenRepository ordenRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProductoRepository productoRepository;

    public OrdenService(OrdenRepository ordenRepository,
                        UsuarioRepository usuarioRepository,
                        ProductoRepository productoRepository) {
        this.ordenRepository = ordenRepository;
        this.usuarioRepository = usuarioRepository;
        this.productoRepository = productoRepository;
    }

    public List<OrdenDto> listarTodas() {
        return ordenRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<OrdenDto> listarPorUsuario(Long usuarioId) {
        return ordenRepository.findByUsuarioId(usuarioId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    /**
     * VULNERABILIDAD A01:2021 - Broken Object Level Authorization (IDOR)
     * Cualquier usuario autenticado o anónimo puede consultar cualquier orden
     * simplemente alterando el parámetro de ruta `id`, sin verificación de pertenencia.
     */
    public OrdenDto obtenerPorId(Long id) {
        Orden orden = ordenRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Orden con ID " + id + " no encontrada"));
        return toDto(orden);
    }

    /**
     * VULNERABILIDAD A03:2021 - Stored Cross-Site Scripting (XSS)
     * Se persiste `notasEntrega` tal cual en `notasEntregaHtml` sin sanitizar ni escapar etiquetas HTML/JS.
     */
    @Transactional
    public OrdenDto crearOrden(CrearOrdenDto dto) {
        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado con ID: " + dto.getUsuarioId()));

        Orden orden = new Orden();
        orden.setNumeroOrden("ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        orden.setUsuario(usuario);
        orden.setFechaHora(LocalDateTime.now());
        orden.setEstado("CONFIRMADA");
        orden.setDireccionEntrega(dto.getDireccionEntrega());
        orden.setNotasEntrega(dto.getNotasEntrega());
        // Almacena sin sanitización para demostrar XSS persistente en visor de entrega
        orden.setNotasEntregaHtml(dto.getNotasEntrega());

        BigDecimal total = BigDecimal.ZERO;
        List<ItemOrden> items = new ArrayList<>();

        for (CrearOrdenDto.ItemPedidoDto itemDto : dto.getItems()) {
            Producto producto = productoRepository.findById(itemDto.getProductoId())
                    .orElseThrow(() -> new IllegalArgumentException("Producto ID " + itemDto.getProductoId() + " no existe"));

            if (producto.getStock() < itemDto.getCantidad()) {
                throw new IllegalStateException("Stock insuficiente para: " + producto.getNombre());
            }

            producto.setStock(producto.getStock() - itemDto.getCantidad());
            productoRepository.save(producto);

            ItemOrden item = new ItemOrden();
            item.setOrden(orden);
            item.setProducto(producto);
            item.setCantidad(itemDto.getCantidad());
            item.setPrecioUnitario(producto.getPrecio());
            BigDecimal subtotal = producto.getPrecio().multiply(BigDecimal.valueOf(itemDto.getCantidad()));
            item.setSubtotal(subtotal);

            items.add(item);
            total = total.add(subtotal);
        }

        orden.setItems(items);
        orden.setTotal(total);

        Orden guardada = ordenRepository.save(orden);
        return toDto(guardada);
    }

    private OrdenDto toDto(Orden orden) {
        OrdenDto dto = new OrdenDto();
        dto.setId(orden.getId());
        dto.setNumeroOrden(orden.getNumeroOrden());
        dto.setUsuarioId(orden.getUsuario().getId());
        dto.setClienteUsername(orden.getUsuario().getUsername());
        dto.setClienteNombre(orden.getUsuario().getNombreCompleto());
        dto.setTotal(orden.getTotal());
        dto.setFechaHora(orden.getFechaHora());
        dto.setEstado(orden.getEstado());
        dto.setDireccionEntrega(orden.getDireccionEntrega());
        dto.setNotasEntrega(orden.getNotasEntrega());
        dto.setNotasEntregaHtml(orden.getNotasEntregaHtml());

        List<ItemOrdenDto> items = orden.getItems().stream().map(i -> new ItemOrdenDto(
                i.getId(),
                i.getProducto().getId(),
                i.getProducto().getNombre(),
                i.getCantidad(),
                i.getPrecioUnitario(),
                i.getSubtotal()
        )).collect(Collectors.toList());

        dto.setItems(items);
        return dto;
    }
}
