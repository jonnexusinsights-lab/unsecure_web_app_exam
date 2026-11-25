package cr.ac.ucr.if0009.insecureshop.controller;

import cr.ac.ucr.if0009.insecureshop.dto.CrearOrdenDto;
import cr.ac.ucr.if0009.insecureshop.dto.OrdenDto;
import cr.ac.ucr.if0009.insecureshop.service.OrdenService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ordenes")
@CrossOrigin(origins = "*")
public class OrdenController {

    private final OrdenService ordenService;

    public OrdenController(OrdenService ordenService) {
        this.ordenService = ordenService;
    }

    @GetMapping
    public ResponseEntity<List<OrdenDto>> listar(@RequestParam(name = "usuarioId", required = false) Long usuarioId) {
        if (usuarioId != null) {
            return ResponseEntity.ok(ordenService.listarPorUsuario(usuarioId));
        }
        return ResponseEntity.ok(ordenService.listarTodas());
    }

    /**
     * VULNERABILIDAD A01:2021 - Broken Object Level Authorization (IDOR)
     * Retorna la orden directamente por su ID numérico sin validar pertenencia ni rol.
     */
    @GetMapping("/{id}")
    public ResponseEntity<OrdenDto> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ordenService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<OrdenDto> crear(@Valid @RequestBody CrearOrdenDto dto) {
        OrdenDto orden = ordenService.crearOrden(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(orden);
    }
}
