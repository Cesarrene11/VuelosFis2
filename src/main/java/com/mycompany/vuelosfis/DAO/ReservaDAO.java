package com.mycompany.vuelosfis.DAO;

import com.mycompany.vuelosfis.modelo.Reserva;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAO {
    private final String ARCHIVO = "reservas.txt";

public boolean insertar(com.mycompany.vuelosfis.modelo.Reserva r) {
    try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO, true))) {
        
        String listaAsientos = "";
        for (com.mycompany.vuelosfis.modelo.Asiento a : r.getAsientos()) {
            listaAsientos += a.getFila() + a.getColumna() + " ";
        }

        String ruta = r.getVuelo().getRuta().getOrigen() + " -> " + r.getVuelo().getRuta().getDestino();

     
        String lineaTecnica = r.getUsuarioLogueado() + ";" 
                            + r.getVuelo().getCodigoVuelo() + ";" 
                            + r.getAsientos().size() + ";" 
                            + listaAsientos.trim() + ";" 
                            + ruta + ";" 
                            + r.getTotal();

        bw.write(lineaTecnica);
        bw.newLine(); 

        return true;
    } catch (java.io.IOException e) {
        return false;
    }
}
public List<String[]> obtenerPorUsuario(String usuarioLogueado) {

    List<String[]> lista = new ArrayList<>();
    try (BufferedReader br = new BufferedReader(new FileReader("reservas.txt"))) {
        String linea;
        while ((linea = br.readLine()) != null) {
            String[] datos = linea.split(";");
         
            if (datos[0].equals(usuarioLogueado)) {
              
                String[] fila = {
                    datos[1], 
                    datos[2],
                    datos[3], 
                    datos[4],  
                    datos[5] 
                };
                lista.add(fila);
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return lista;
}
}
