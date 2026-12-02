package ejercicio5.sisregistro.controlador;

import ejercicio5.sisregistro.modelo.Usuario;
import ejercicio5.sisregistro.servicio.IUsuarioServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "http://localhost:5173")

public class UsuarioRestControlador {

    private final IUsuarioServicio usuarioServicio;

    public UsuarioRestControlador(IUsuarioServicio usuarioServicio) {
        this.usuarioServicio = usuarioServicio;
    }

    // Servicio web para autenticar un usuario
    @PostMapping("/login")
            public ResponseEntity<?> login (@RequestBody Usuario usuario) {
    Usuario usuarioAutenticado = usuarioServicio.autenticar(
                usuario.getUsuario(),
                usuario.getContraseña()
        );

        if (usuarioAutenticado == null) {
            return ResponseEntity
                    .status(401)
                    .body("Usuario o contraseña incorrectos");
        }

        return ResponseEntity.ok(usuarioAutenticado);
    }

    // Servicio web para registrar un nuevo usuario
    @PostMapping("/registro")
    public ResponseEntity<?> registrar(@RequestBody Usuario usuario) {

        Usuario usuarioRegistrado = usuarioServicio.Registrar(usuario);
        return ResponseEntity.ok(usuarioRegistrado);     
    } 
}
