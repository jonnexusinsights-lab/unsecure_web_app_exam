package cr.ac.ucr.if0009.insecureshop.service;

import cr.ac.ucr.if0009.insecureshop.dto.LoginRequest;
import cr.ac.ucr.if0009.insecureshop.dto.LoginResponse;
import cr.ac.ucr.if0009.insecureshop.model.Usuario;
import cr.ac.ucr.if0009.insecureshop.repository.UsuarioRepository;
import cr.ac.ucr.if0009.insecureshop.util.JwtUtil;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final JwtUtil jwtUtil;

    public AuthService(UsuarioRepository usuarioRepository, JwtUtil jwtUtil) {
        this.usuarioRepository = usuarioRepository;
        this.jwtUtil = jwtUtil;
    }

    public LoginResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new IllegalArgumentException("Usuario o contraseña incorrectos"));

        // VULNERABILIDAD A02/A07: Verificación en texto plano (sin BCrypt)
        if (!usuario.getPassword().equals(request.getPassword())) {
            throw new IllegalArgumentException("Usuario o contraseña incorrectos");
        }

        String token = jwtUtil.generarToken(usuario.getUsername(), usuario.getRol().name(), usuario.getId());
        return new LoginResponse(
                token,
                usuario.getUsername(),
                usuario.getNombreCompleto(),
                usuario.getCorreo(),
                usuario.getRol().name(),
                usuario.getId()
        );
    }
}
