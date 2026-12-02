package ejercicio5.sisregistro.servicio;

import java.util.List;
import ejercicio5.sisregistro.modelo.Cliente;


public interface IClienteServicio {
    
    List<Cliente> listarClientes(); 
    
    void guardarCliente (Cliente cliente);
    
    Cliente buscarPorId(Integer id);
    
    void eliminarCliente(Integer id);
        
}

