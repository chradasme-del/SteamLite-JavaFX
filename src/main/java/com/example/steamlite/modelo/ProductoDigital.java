package com.example.steamlite.modelo;

public abstract class ProductoDigital implements IVendible {
    private String codigo;
    private String nombre;
    private double precioBase;
    private String estado;
    private Desarrollador desarrollador;

    public ProductoDigital(String codigo, String nombre, double precioBase, String estado, Desarrollador desarrollador) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.estado = estado;
        this.desarrollador = desarrollador;
    }

    public abstract String getTipo();

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPrecioBase() { return precioBase; }
    public void setPrecioBase(double precioBase) { this.precioBase = precioBase; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Desarrollador getDesarrollador() { return desarrollador; }
    public void setDesarrollador(Desarrollador desarrollador) { this.desarrollador = desarrollador; }
}