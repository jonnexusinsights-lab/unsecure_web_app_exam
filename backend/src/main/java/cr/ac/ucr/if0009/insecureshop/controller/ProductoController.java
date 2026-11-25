package cr.ac.ucr.if0009.insecureshop.controller;

import cr.ac.ucr.if0009.insecureshop.dto.ProductoDto;
import cr.ac.ucr.if0009.insecureshop.service.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public ResponseEntity<List<ProductoDto>> listar() {
        return ResponseEntity.ok(productoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDto> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.obtenerPorId(id));
    }

    /**
     * VULNERABILIDAD A03:2021 - SQL Injection
     * Invoca búsqueda vulnerable que concatena directamente el término sin parametrizar.
     */
    @GetMapping("/buscar")
    public ResponseEntity<List<ProductoDto>> buscar(@RequestParam(name = "termino", defaultValue = "") String termino) {
        return ResponseEntity.ok(productoService.buscarPorTermino(termino));
    }
}
