
package ejercicio5.sisregistro.servicio;

import ejercicio5.sisregistro.modelo.Usuario;
import ejercicio5.sisregistro.repositorio.IUsuarioRepositorio;
import org.springframework.stereotype.Service;


@Service
public class UsuarioServicioImpl implements IUsuarioServicio {

    private final IUsuarioRepositorio usuarioRepositorio;

    public UsuarioServicioImpl(IUsuarioRepositorio usuarioRepositorio) {
        this.usuarioRepositorio = usuarioRepositorio;
    }

    // Busca el usuario y valida que la contraseña coincida
    @Override
    public Usuario autenticar(String usuario, String contraseña) {
        return usuarioRepositorio
                .findById(usuario)
                .filter(u -> u.getContraseña().equals(contraseña))
                .orElse(null);
    }

    @Override
    public Usuario Registrar(Usuario usuario) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}