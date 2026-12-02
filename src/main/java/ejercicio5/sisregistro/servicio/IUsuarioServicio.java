
package ejercicio5.sisregistro.servicio;

import ejercicio5.sisregistro.modelo.Usuario;


public interface IUsuarioServicio {
    
    Usuario autenticar (String usuario, String contraseña);
    
    Usuario Registrar (Usuario usuario);
    
}
