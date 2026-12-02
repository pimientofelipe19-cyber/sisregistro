
package ejercicio5.sisregistro.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;



@Entity
@Table(name = "cliente")
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id_cliente")
    private Integer idCliente;
    
    @NotBlank(message = "El nombre es Obligatorio")
    @Size(max = 30)
    private String nombre;
    
        @NotBlank(message = "El apellido es Obligatorio")
    @Size(max = 30)
    private String apellido;
        
        @NotBlank(message = "El telefono es Obligatorio")
    @Size(max = 30)
    private String telefono;
        
        @NotBlank(message = "El correo es Obligatorio")
    @Email (message = "Debe ingresar un formato de correo valido")    
    @Size(max = 30)
    private String correo;    
        
//Constructor vacio
        
public Cliente(){}      

    public Integer getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
}

