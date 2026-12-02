package ejercicio5.sisregistro.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ejercicio5.sisregistro.modelo.Cliente;

@Repository
public interface IClienteRepositorio extends JpaRepository <Cliente, Integer> {

}