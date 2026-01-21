package com.mycompany.vuelosfis.controlador;

import com.mycompany.vuelosfis.modelo.*;
import java.util.List;

public class ReservaController {
    

    public String validarDatos(String cedula, String nacionalidad, String genero, 
                               String telefono, String tarjeta, String fecha, String cvv) {
        
        if (cedula.isEmpty() || nacionalidad.isEmpty() || genero.isEmpty() || telefono.isEmpty()) {
            return "Error: Todos los datos personales son obligatorios.";
        }
        
        if (tarjeta.length() != 16) {
            return "Error: El número de tarjeta debe tener 16 dígitos.";
        }
        
        if (fecha.isEmpty() || cvv.length() < 3) {
            return "Error: Verifique los datos de seguridad de la tarjeta.";
        }
        
        return "OK";
    }

    public void procesarReserva(Vuelo vuelo, List<Asiento> asientos, String cedula, double total) {
        System.out.println("Reserva confirmada para: " + cedula);
        System.out.println("Total pagado: $" + total);
 
        for (Asiento a : asientos) {
            a.setOcupado(true);
        }
    }
}
