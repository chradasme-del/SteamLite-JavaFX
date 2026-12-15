package com.example.steamlite.modelo;

public class Juego extends ProductoDigital {
    private String genero;
    private double pesoGB;

    public Juego(String codigo, String nombre, double precioBase, String estado, Desarrollador desarrollador, String genero, double pesoGB) {
        super(codigo, nombre, precioBase, estado, desarrollador);
        this.genero = genero;
        this.pesoGB = pesoGB;
    }

    @Override
    public String getTipo() { return "JUEGO"; }

    @Override
    public double calcularPrecioFinal() {
        return Math.round(getPrecioBase() * 1.19); // +19% IVA
    }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public double getPesoGB() { return pesoGB; }
    public void setPesoGB(double pesoGB) { this.pesoGB = pesoGB; }
}