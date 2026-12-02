
package ejercicio5.sisregistro.controlador;

/*import jakarta.validation.Valid;*/
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ejercicio5.sisregistro.modelo.Cliente;
import ejercicio5.sisregistro.servicio.IClienteServicio;
import jakarta.validation.Valid;




@Controller
@RequestMapping("/clientes") // Equivale a la URL del Servlet @WebServlet("/
public class ClienteControlador {
    @Autowired
    private IClienteServicio service;
    
    @GetMapping
    public String inicio(){
        return "index";
    }
    
    @GetMapping ("/registrar")
    public String VistaRegistrar(Model model){
        Model addAttribute = model.addAttribute("cliente", new Cliente());
        return "Cliente-registrar";
        
    }
    
    @GetMapping ("/consultar")
    public String VistaConsultar(Model model){
        model.addAttribute("clientes", service.listarClientes());
        return "cliente-consultar";
    }
    
    @PostMapping ("/guardar")
    public String guardar(@Valid @ModelAttribute("cliente") Cliente cliente, BindingResult result, Model model){
        if (result.hasErrors()) {
            return "cliente-registrar";
        }
        service.guardarCliente(cliente);
        return "redirect:/clientes/consultar";
     }
    
    @GetMapping("/editar/{id}")
    public String vistaEditar(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("cliente", service.buscarPorId(id));
        return "cliente-actualizar";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") Integer id) {
        service.eliminarCliente(id);
        return "redirect:/clientes/consultar";
    }


    
}
