package com.example.steamlite.modelo;

public class Desarrollador {
    private String codigoEstudio;
    private String nombreEstudio;
    private String pais;

    public Desarrollador(String codigoEstudio, String nombreEstudio, String pais) {
        this.codigoEstudio = codigoEstudio;
        this.nombreEstudio = nombreEstudio;
        this.pais = pais;
    }

    public String getCodigoEstudio() { return codigoEstudio; }
    public String getNombreEstudio() { return nombreEstudio; }
    public String getPais() { return pais; }

    @Override
    public String toString() { return nombreEstudio; }
}