package com.example.steamlite.modelo;

public class DLC extends ProductoDigital {
    private String juegoBase;
    private String tipoContenido;

    public DLC(String codigo, String nombre, double precioBase, String estado, Desarrollador desarrollador, String juegoBase, String tipoContenido) {
        super(codigo, nombre, precioBase, estado, desarrollador);
        this.juegoBase = juegoBase;
        this.tipoContenido = tipoContenido;
    }

    @Override
    public String getTipo() { return "DLC"; }

    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase(); // Precio directo
    }

    public String getJuegoBase() { return juegoBase; }
    public void setJuegoBase(String juegoBase) { this.juegoBase = juegoBase; }
    public String getTipoContenido() { return tipoContenido; }
    public void setTipoContenido(String tipoContenido) { this.tipoContenido = tipoContenido; }
}