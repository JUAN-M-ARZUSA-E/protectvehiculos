package com.mycompany.proyectovehiculo;

public class Moto extends Vehiculo implements Transportable {
    private String tipo;

    public Moto(String marca, String modelo, int anio) {
        super(marca, modelo, anio);
        this.tipo = "Desconocido";
    }

    public Moto(String marca, String modelo, int anio, String tipo) {
        super(marca, modelo, anio);
        this.tipo = tipo;
    }

    @Override
    public void arrancar() {
        System.out.println("La moto " + marca + " está rugiendo.");
    }

    @Override
    public void detener() {
        System.out.println("La moto " + marca + " se ha apagado.");
    }

    @Override
    public int capacidadTransporte() {
        return 2;
    }
}
