
package com.mycompany.vuelosfis.modelo;

public class Vuelo {
    private String codigoVuelo; 
    private String fecha; 
    private String horaSalida; 
    private String horaLlegada; 
    private double precio; 
    private String estado; 
    private Ruta ruta;      
    private Avion avion;
    
    public Vuelo(){
        
    }

    public String getCodigoVuelo() {
        return codigoVuelo;
    }

    public String getFecha() {
        return fecha;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public String getHoraLlegada() {
        return horaLlegada;
    }

    public double getPrecio() {
        return precio;
    }

    public String getEstado() {
        return estado;
    }

    public void setCodigoVuelo(String codigoVuelo) {
        this.codigoVuelo = codigoVuelo;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setHoraSalida(String horaSalida) {
        this.horaSalida = horaSalida;
    }

    public void setHoraLlegada(String horaLlegada) {
        this.horaLlegada = horaLlegada;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Ruta getRuta() {
        return ruta;
    }

    public Avion getAvion() {
        return avion;
    }

    public void setRuta(Ruta ruta) {
        this.ruta = ruta;
    }

    public void setAvion(Avion avion) {
        this.avion = avion;
    }
           
}
