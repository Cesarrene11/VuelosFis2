
package com.mycompany.vuelosfis.controlador;

import com.mycompany.vuelosfis.modelo.Asiento;
import java.util.ArrayList;
import java.util.List;

public class AsientoController {


public List<Asiento> generarAsientos(String codigoVuelo) {
    List<Asiento> lista = new ArrayList<>();
    String[] filas = {"1", "2", "3", "4", "5", "6", "7"};
    String[] columnas = {"A", "B", "C", "D"};


    for (String f : filas) {
        for (String c : columnas) {
            Asiento a = new Asiento();
            a.setFila(Integer.parseInt(f)); 
            a.setColumna(c);
            
            if (f.equals("1") || f.equals("2")) a.setClase("Primera Clase");
            else if (f.equals("3") || f.equals("4")) a.setClase("Ejecutiva");
            else a.setClase("Economica");
            
            a.setOcupado(false); 
            lista.add(a);
        }
    }

    //leer reservas y marcar ocupados 
    try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader("reservas.txt"))) {
        String linea;
        while ((linea = br.readLine()) != null) {
            String[] d = linea.split(";");
            
            if (d.length >= 4 && d[1].equals(codigoVuelo)) {
                String[] asientosOcupados = d[3].split(" "); 
                
                for (String codOcupado : asientosOcupados) {
                    for (Asiento asiento : lista) {
                        String idAsiento = asiento.getFila() + asiento.getColumna();
                        if (idAsiento.equals(codOcupado)) {
                            asiento.setOcupado(true);
                        }
                    }
                }
            }
        }
    } catch (java.io.IOException e) {

    }

    return lista;
}
public double calcularRecargo(String clase, double precioBaseVuelo) {
    if (clase == null) return 0.0;
    
    String c = clase.toLowerCase().trim();

    if (c.contains("primera")) {
        return 500.0; 
    } else if (c.contains("ejecutiva")) {
        return 200.0; 
    } 

    return 0.0; 
}
}
