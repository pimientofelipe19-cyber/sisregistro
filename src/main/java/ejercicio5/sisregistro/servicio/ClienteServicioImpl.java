package ejercicio5.sisregistro.servicio;

import ejercicio5.sisregistro.modelo.Cliente;
import ejercicio5.sisregistro.repositorio.IClienteRepositorio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteServicioImpl implements IClienteServicio {

    @Autowired
    private IClienteRepositorio repository;

    @Override
    public List<Cliente> listarClientes() {
        return repository.findAll();
    }

    @Override
    public void guardarCliente(Cliente cliente) {
        repository.save(cliente);
    }

    @Override
    public Cliente buscarPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminarCliente(Integer id) {
        repository.deleteById(id);
    }
}