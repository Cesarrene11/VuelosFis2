
package com.mycompany.vuelosfis.modelo;

public class Ruta {
    private String origen; 
    private String destino; 
    private String duracion; 
    
    public Ruta(){
        
    }

    public String getOrigen() {
        return origen;
    }

    public String getDestino() {
        return destino;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }
            
}
