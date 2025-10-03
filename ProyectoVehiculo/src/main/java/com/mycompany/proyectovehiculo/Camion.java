package com.mycompany.proyectovehiculo;

public class Camion extends Vehiculo implements Transportable {
    private double capacidadCarga;

    public Camion(String marca, String modelo, int anio, double capacidadCarga) {
        super(marca, modelo, anio);
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public void arrancar() {
        System.out.println("El camión " + marca + " está encendiendo.");
    }

    @Override
    public void detener() {
        System.out.println("El camión " + marca + " ha frenado.");
    }

    @Override
    public int capacidadTransporte() {
        return (int) capacidadCarga;
    }
}
