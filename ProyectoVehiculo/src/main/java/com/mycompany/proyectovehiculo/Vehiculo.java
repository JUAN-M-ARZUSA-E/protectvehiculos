package com.mycompany.proyectovehiculo;

public abstract class Vehiculo {
    protected String marca;
    protected String modelo;
    protected int anio;

    public Vehiculo(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    // Métodos abstractos
    public abstract void arrancar();
    public abstract void detener();

    // Método normal
    public String getInfo() {
        return "Marca: " + marca + ", Modelo: " + modelo + ", Año: " + anio;
    }
}

