package com.mycompany.vuelosfis.controlador;

import com.mycompany.vuelosfis.modelo.Vuelo;
import com.mycompany.vuelosfis.modelo.Ruta;
import com.mycompany.vuelosfis.modelo.Avion;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
public class VueloController {
    private List<Vuelo> vuelos;
    private Random random = new Random();

    public VueloController() {
       
    }

    public List<Vuelo> listarVuelos() {
        return obtenerVuelosDesdeArchivo();
    }
    //lee datos de los vuelos desde el txt
private List<Vuelo> obtenerVuelosDesdeArchivo() {
        List<Vuelo> lista = new ArrayList<>();
        java.io.File archivo = new java.io.File("vuelos.txt");

        if (!archivo.exists()) return lista;

        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] d = linea.split(";");
                if (d.length < 10) continue;

                Vuelo v = new Vuelo();
                v.setCodigoVuelo(d[0]);
                v.setFecha(d[1]);
                v.setHoraSalida(d[2]);
                v.setHoraLlegada(d[3]);
                v.setPrecio(Double.parseDouble(d[4]));
                
                Ruta r = new Ruta();
                r.setOrigen(d[5]);
                r.setDestino(d[6]);
                r.setDuracion(d[7]);
                v.setRuta(r);

                Avion a = new Avion();
                a.setModelo(d[8]);
                a.setCapacidad(Integer.parseInt(d[9]));
                v.setAvion(a);

                lista.add(v);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}

