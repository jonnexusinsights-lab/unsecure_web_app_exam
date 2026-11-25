package cr.ac.ucr.if0009.insecureshop.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
public class RootController {

    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> root() {
        return ResponseEntity.ok(Map.of(
                "aplicacion", "InsecureShop API - Laboratorio Forense / Examen II",
                "estado", "EN_LINEA",
                "version", "1.0.0-VULNERABLE",
                "timestamp", LocalDateTime.now().toString(),
                "endpoints", Map.of(
                        "auth", "/api/auth/login",
                        "productos", "/api/productos",
                        "buscar_productos", "/api/productos/buscar?termino=",
                        "ordenes", "/api/ordenes",
                        "h2_console", "/h2-console"
                )
        ));
    }
}
