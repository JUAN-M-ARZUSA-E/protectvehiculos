package com.mycompany.proyectovehiculo;

public class Main {
    public static void main(String[] args) {
        Vehiculo[] flota = new Vehiculo[3];
        flota[0] = new Coche("Toyota", "Corolla", 2020, 4);
        flota[1] = new Moto("Honda", "CBR", 2022, "Deportiva");
        flota[2] = new Camion("Volvo", "FM", 2021, 10.0);

        for (Vehiculo v : flota) {
            v.arrancar();
            v.detener();
            System.out.println(v.getInfo());

            if (v instanceof Transportable) {
                Transportable t = (Transportable) v;
                System.out.println("Capacidad de transporte: " + t.capacidadTransporte());
            }

            if (v instanceof Coche) {
                Coche c = (Coche) v;
                System.out.println(c.getInfo(true));
            }

            System.out.println("----");
        }
    }
}
