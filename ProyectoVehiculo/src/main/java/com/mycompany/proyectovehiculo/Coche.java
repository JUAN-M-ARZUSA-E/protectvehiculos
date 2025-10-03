package com.mycompany.proyectovehiculo;

// Coche hereda de Vehiculo e implementa Transportable
public class Coche extends Vehiculo implements Transportable {
    private int numeroPuertas;

    // 🔹 Único constructor (NO repitas este bloque 2 veces)
    public Coche(String marca, String modelo, int anio, int numeroPuertas) {
        super(marca, modelo, anio);   // Llama al constructor de Vehiculo
        this.numeroPuertas = numeroPuertas;
    }

    @Override
    public void arrancar() {
        System.out.println("El coche " + marca + " está arrancando.");
    }

    @Override
    public void detener() {
        System.out.println("El coche " + marca + " se ha detenido.");
    }

    @Override
    public int capacidadTransporte() {
        return 5;
    }

    // 🔹 Sobrecarga de getInfo
    public String getInfo(boolean incluirDetalles) {
        String info = super.getInfo();
        if (incluirDetalles) {
            info += " | Puertas: " + numeroPuertas;
        }
        return info;
    }

    // 🔹 Getter y Setter de numeroPuertas (opcional)
    public int getNumeroPuertas() {
        return numeroPuertas;
    }

    public void setNumeroPuertas(int numeroPuertas) {
        this.numeroPuertas = numeroPuertas;
    }
}
