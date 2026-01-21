
package com.mycompany.vuelosfis.modelo;

public class Avion {
    private String codigoAvion; 
    private String modelo; 
    private int capacidad; 
    
   public Avion(){
       
   }

    public String getCodigoAvion() {
        return codigoAvion;
    }

    public String getModelo() {
        return modelo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCodigoAvion(String codigoAvion) {
        this.codigoAvion = codigoAvion;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

   
}
