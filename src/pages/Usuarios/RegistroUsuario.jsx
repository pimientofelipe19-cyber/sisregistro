import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { registrarUsuario } from "../../services/usuarioService";
import "./RegistroUsuario.css";

function RegistroUsuario() {
  const [usuario, setUsuario] = useState("");
  const [contraseña, setContraseña] = useState("");
  const [idCliente, setIdCliente] = useState("");

  const [mensaje, setMensaje] = useState("");
  const [error, setError] = useState("");

  const navigate = useNavigate();

  const manejarRegistro = async (e) => {
    e.preventDefault();

    setMensaje("");
    setError("");

    try {
      await registrarUsuario({
        usuario,
        contraseña,
        idCliente: Number(idCliente)
      });

      setMensaje("Usuario registrado correctamente");
      setUsuario("");
      setContraseña("");
      setIdCliente("");
    } catch (error) {
      console.error("Error al registrar usuario:", error);
      setError("No fue posible registrar el usuario");
    }
  };

  return (
    <div className="registro-usuario-page">
      <div className="registro-usuario-container">
        <div className="registro-usuario-header">
          <h1>Registrar usuario</h1>
          <p>Ingrese la información del nuevo usuario</p>
        </div>

        <form onSubmit={manejarRegistro}>
          <div className="registro-usuario-group">
            <label htmlFor="usuario">Usuario</label>
            <input
              id="usuario"
              type="text"
              value={usuario}
              onChange={(e) => setUsuario(e.target.value)}
              placeholder="Ingrese el usuario"
              required
            />
          </div>

          <div className="registro-usuario-group">
            <label htmlFor="contraseña">Contraseña</label>
            <input
              id="contraseña"
              type="password"
              value={contraseña}
              onChange={(e) => setContraseña(e.target.value)}
              placeholder="Ingrese la contraseña"
              required
            />
          </div>

          <div className="registro-usuario-group">
            <label htmlFor="idCliente">ID del cliente</label>
            <input
              id="idCliente"
              type="number"
              value={idCliente}
              onChange={(e) => setIdCliente(e.target.value)}
              placeholder="Ingrese el ID del cliente"
              required
            />
          </div>

          <button type="submit" className="registro-usuario-button">
            Registrar usuario
          </button>
        </form>

        {mensaje && (
          <div className="modal-overlay">
            <div className="modal-mensaje">
              <div className="modal-icono">
                <span>Registro exitoso</span>
              </div>
              <p>{mensaje}</p>
              <button
                type="button"
                className="modal-boton"
                onClick={() => navigate("/login")}
              >
                Ir al inicio de sesión
              </button>
            </div>
          </div>
        )}

        {error && (
          <div className="modal-overlay">
            <div className="modal-mensaje modal-error">
              <div className="modal-icono">
                <span>Registro no realizado</span>
              </div>
              <p>{error}</p>
              
              <button
                type="button"
                className="modal-boton"
                onClick={() => navigate("/login")}
              >
                Ir al inicio de sesión
              </button>
            </div>
          </div>
        )}
      </div>
    </div>
  );
}

export default RegistroUsuario;