package edu.upc.dsa.eetaclife.models;

public class Evento {

    private int idEvento;
    private String nombre;
    private String descripcion;
    private String imagenUrl;
    private String fechaInicio;
    private String fechaFin;

    public int getIdEvento() {
        return idEvento;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }
}