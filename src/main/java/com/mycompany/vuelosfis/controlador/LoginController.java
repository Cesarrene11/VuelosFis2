package com.mycompany.vuelosfis.controlador;

import com.mycompany.vuelosfis.modelo.Usuario;
import com.mycompany.vuelosfis.DAO.UsuarioDAO;
import com.mycompany.vuelosfis.util.Sesion; 
import java.util.List;

public class LoginController {

    private List<Usuario> usuarios;
    private UsuarioDAO usuarioDAO;
    private int siguienteId = 1;

    public LoginController() {
        usuarioDAO = new UsuarioDAO();            
        usuarios = usuarioDAO.cargarUsuarios();    
       
        for (Usuario u : usuarios) {
            if (u.getIdUsuario() >= siguienteId) {
                siguienteId = u.getIdUsuario() + 1;
            }
        }
    }

    // Registrar usuario (Modificado para recibir nombre completo)
    public boolean registrarUsuario(String nombreCompleto, String correo, String contrasena) {
        if (buscarUsuarioPorCorreo(correo) != null) {
            return false; // ya existe
        }

        Usuario u = new Usuario();
        u.setIdUsuario(siguienteId++);
        u.setNombre(nombreCompleto); // Aquí ya va "Nombre + Apellido"
        u.setCorreo(correo);
        u.setContrasena(contrasena);

        boolean exito = usuarioDAO.guardarUsuario(u); 
        if (exito) {
            usuarios.add(u);
            // Al registrarse con éxito, también llenamos la Sesión
            Sesion.nombreUsuario = u.getNombre();
            Sesion.correoUsuario = u.getCorreo();
        }
        return exito;
    }

    // Iniciar sesión
    public Usuario iniciarSesion(String correo, String contrasena) {
        for (Usuario u : usuarios) {
            if (u.getCorreo().equalsIgnoreCase(correo) &&
                u.getContrasena().equals(contrasena)) {
                
                // Guardamos los datos en la sesión global para los tickets
                Sesion.nombreUsuario = u.getNombre();
                Sesion.correoUsuario = u.getCorreo();
                
                return u; 
            }
        }
        return null; 
    }

    private Usuario buscarUsuarioPorCorreo(String correo) {
        for (Usuario u : usuarios) {
            if (u.getCorreo().equalsIgnoreCase(correo)) {
                return u;
            }
        }
        return null;
    }
}