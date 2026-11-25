package cr.ac.ucr.if0009.insecureshop.controller;

import cr.ac.ucr.if0009.insecureshop.dto.LoginRequest;
import cr.ac.ucr.if0009.insecureshop.dto.LoginResponse;
import cr.ac.ucr.if0009.insecureshop.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }
}
