package cr.ac.ucr.if0009.insecureshop.service;

import cr.ac.ucr.if0009.insecureshop.dto.ProductoDto;
import cr.ac.ucr.if0009.insecureshop.model.Producto;
import cr.ac.ucr.if0009.insecureshop.repository.ProductoRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    @PersistenceContext
    private EntityManager entityManager;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<ProductoDto> listarTodos() {
        return productoRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public ProductoDto obtenerPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Producto con ID " + id + " no encontrado"));
        return toDto(producto);
    }

    /**
     * VULNERABILIDAD A03:2021 - SQL Injection
     * Concatenación directa de parámetros sin consultas parametrizadas ni JPQL seguro.
     * Permite vectores de inyección como: ' UNION SELECT ... o ' OR '1'='1
     */
    @SuppressWarnings("unchecked")
    public List<ProductoDto> buscarPorTermino(String termino) {
        String sql = "SELECT * FROM PRODUCTOS WHERE (" +
                "NOMBRE LIKE '%" + termino + "%' OR " +
                "DESCRIPCION LIKE '%" + termino + "%')";

        List<Producto> productos = entityManager.createNativeQuery(sql, Producto.class).getResultList();

        return productos.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private ProductoDto toDto(Producto p) {
        ProductoDto dto = new ProductoDto();
        dto.setId(p.getId());
        dto.setCodigo(p.getCodigo());
        dto.setNombre(p.getNombre());
        dto.setDescripcion(p.getDescripcion());
        dto.setPrecio(p.getPrecio());
        dto.setStock(p.getStock());
        dto.setCategoria(p.getCategoria());
        dto.setImagenUrl(p.getImagenUrl());
        return dto;
    }
}
