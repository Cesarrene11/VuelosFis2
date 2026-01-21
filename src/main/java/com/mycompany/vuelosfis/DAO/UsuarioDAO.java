package com.mycompany.vuelosfis.DAO;

import com.mycompany.vuelosfis.modelo.Usuario;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    private String ARCHIVO = "usuarios.txt";

    // Guardar un usuario 
    public boolean guardarUsuario(Usuario u) {
        BufferedWriter bw = null;
        try {
           
            FileWriter fw = new FileWriter(ARCHIVO, true);
            bw = new BufferedWriter(fw);
            
            String linea = u.getIdUsuario() + "," 
                         + u.getNombre() + "," 
                         + u.getCorreo() + "," 
                         + u.getContrasena();
            
            bw.write(linea);
            bw.newLine(); 
            
            bw.close();
            return true;
        } catch (IOException e) {
            System.out.println("No se pudo guardar el usuario");
            return false;
        }
    }

    // Cargar la lista de usuarios 
    public List<Usuario> cargarUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        File f = new File(ARCHIVO);
        
      
        if (f.exists() == false) {
            return lista;
        }

        BufferedReader br = null;
        try {
            FileReader fr = new FileReader(f);
            br = new BufferedReader(fr);
            
            String linea = "";
            while ((linea = br.readLine()) != null) {
                
                // Dividir la línea por las comas
                String[] datos = linea.split(",");
                
                // Si la linea tiene los 4 datos, creamos el objeto
                if (datos.length == 4) {
                    Usuario usu = new Usuario();
                    
                    // Convertir el ID de String a número entero
                    int id = Integer.parseInt(datos[0]);
                    
                    usu.setIdUsuario(id);
                    usu.setNombre(datos[1]);
                    usu.setCorreo(datos[2]);
                    usu.setContrasena(datos[3]);
                    
                    lista.add(usu);
                }
            }
            br.close(); // Cerrar manualmente al terminar el ciclo
        } catch (IOException e) {
            System.out.println("Error al cargar los datos del archivo");
        }
        
        return lista;
    }
}