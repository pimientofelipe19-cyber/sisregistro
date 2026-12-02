import { createContext, useContext, useState } from "react";

const AuthContext = createContext();

export function AuthProvider({ children }) {
  const [usuarioAutenticado, setUsuarioAutenticado] = useState(null);

  const guardarUsuario = (datosUsuario) => {
    setUsuarioAutenticado(datosUsuario);
  };

  const cerrarSesion = () => {
    setUsuarioAutenticado(null);
  };

  return (
    <AuthContext.Provider
      value={{
        usuarioAutenticado,
        guardarUsuario,
        cerrarSesion
      }}
    >
      {children}
    </AuthContext.Provider>
  );
}

export function useAuth() {
  return useContext(AuthContext);
}