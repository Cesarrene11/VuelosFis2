
package com.mycompany.vuelosfis.modelo;

public class Asiento {
    private int fila;
    private String columna;
    private String clase; 
    private boolean ocupado; 

    
    public Asiento() {
        this.ocupado = false;
    }

    public Asiento(int fila, String columna, String clase) {
        this.fila = fila;
        this.columna = columna;
        this.clase = clase;
        this.ocupado = false;
    }

    
    public void setFila(int fila) { 
        this.fila = fila; 
    }
    public void setColumna(String columna) {
        this.columna = columna;
    }
    public void setClase(String clase) { 
        this.clase = clase; 
    }
    public void setOcupado(boolean ocupado) {
        this.ocupado = ocupado;
    }

    public int getFila() {
        return fila; 
    }
    public String getColumna() {
        return columna; 
    }
    public String getClase() {
        return clase; 
    }
    public boolean isOcupado() {
        return ocupado; 
    }

    @Override
    public String toString() {
        return fila + columna;
    }
}