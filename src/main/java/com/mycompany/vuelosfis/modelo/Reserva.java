
package com.mycompany.vuelosfis.modelo;

import java.util.List;

public class Reserva {

    private Vuelo vuelo;
    private List<Asiento> asientos;
    private double total;
    
   
    private String usuarioLogueado; 
    private String correoLogueado; 
    private String cedula;
    private String nacionalidad;
    private String genero;
    private String telefono;
    private String numeroTarjeta;

   
    public Reserva(Vuelo vuelo, List<Asiento> asientos, String usuarioLogueado,String correoLogueado, 
                   String cedula, String nacionalidad, String genero, 
                   String telefono, String numeroTarjeta, double total) {
        this.vuelo = vuelo;
        this.asientos = asientos;
        this.usuarioLogueado = usuarioLogueado; 
        this.cedula = cedula;
        this.nacionalidad = nacionalidad;
        this.genero = genero;
        this.telefono = telefono;
        this.numeroTarjeta = numeroTarjeta;
        this.total = total;
        this.correoLogueado = correoLogueado; 
    }

    public Vuelo getVuelo() {
        return vuelo;
    }

    public List<Asiento> getAsientos() {
        return asientos;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public String getGenero() {
        return genero;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public double getTotal() {
        return total;
    }

    public void setVuelo(Vuelo vuelo) {
        this.vuelo = vuelo;
    }

    public void setAsientos(List<Asiento> asientos) {
        this.asientos = asientos;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setNumeroTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public void setUsuarioLogueado(String usuarioLogueado) {
        this.usuarioLogueado = usuarioLogueado;
    }

    public void setCorreoLogueado(String correoLogueado) {
        this.correoLogueado = correoLogueado;
    }

    public String getUsuarioLogueado() {
        return usuarioLogueado;
    }

    public String getCorreoLogueado() {
        return correoLogueado;
    }
    
    
 
}
   
