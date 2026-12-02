package ejercicio5.sisregistro.repositorio;

import ejercicio5.sisregistro.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IUsuarioRepositorio extends JpaRepository<Usuario, String> {
}