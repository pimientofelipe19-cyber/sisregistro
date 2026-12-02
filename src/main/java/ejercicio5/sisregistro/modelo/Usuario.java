
package ejercicio5.sisregistro.modelo;

import jakarta.persistence.*;

@Entity
@Table (name = "usuario")
public class Usuario {
    
    @Id
    @Column (name = "usuario")
    private String usuario;
    
    @Column (name = "contraseña")
    private String contraseña;
    
    @Column (name = "id_cliente")
    private String idCliente;
    
    //Constructor vacio
    public Usuario (){
        
    }
    
    // Get y set

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }
    
    
}
