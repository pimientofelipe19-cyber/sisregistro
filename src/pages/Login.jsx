import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { iniciarSesion } from "../services/usuarioService";
import { useAuth } from "../context/AuthContext";
import "./Login.css";

function Login() {
  const [usuario, setUsuario] = useState("");
  const [contraseña, setContraseña] = useState("");
  const [mensaje, setMensaje] = useState("");

  const navigate = useNavigate();
  const { guardarUsuario } = useAuth();

  const manejarLogin = async (e) => {
    e.preventDefault();
    setMensaje("");

    try {
      const respuesta = await iniciarSesion(usuario, contraseña);
      console.log("Usuario autenticado:", respuesta.data);
      guardarUsuario(respuesta.data);
      navigate("/inicio");
    } catch (error) {
      if (error.response && error.response.status === 401) {
        setMensaje("Usuario o contraseña incorrectos");
      } else {
        setMensaje("No fue posible conectar con el servidor");
      }
    }
  };

  return (
    <div className="login-page">
      <div className="login-container">
        <div className="login-header">
          <h1>Sistema de inventarios</h1>
          <p>Inicio de sesión</p>
        </div>

        <div className="login-body">
          <form onSubmit={manejarLogin}>
            <div className="login-group">
              <label htmlFor="usuario">Usuario</label>
              <input
                id="usuario"
                type="text"
                value={usuario}
                onChange={(e) => setUsuario(e.target.value)}
                placeholder="Ingrese su usuario"
                required
              />
            </div>

            <div className="login-group">
              <label htmlFor="contraseña">Contraseña</label>
              <input
                id="contraseña"
                type="password"
                value={contraseña}
                onChange={(e) => setContraseña(e.target.value)}
                placeholder="Ingrese su contraseña"
                required
              />
            </div>

              <button
                  type="submit"
                  className="login-button"
                  >
                  Iniciar sesión
              </button>

              <button
                  type="button"
                  className="login-register-button"
                  onClick={() => navigate("/usuarios/registrar")}
                  >
                  Crear usuario
              </button>

              {mensaje && (
                    <div className="login-error">
                        {mensaje}
                    </div>
                                  )}
           </form>
        </div>
      </div>
    </div>
    
  );
}

export default Login;