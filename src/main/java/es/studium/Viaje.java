package es.studium;

import java.util.Set;

public class Viaje {
    private String nombreViaje;
    private String origen;
    private String destino;
    private Tren tren;
    private Set<Pasajero> pasajeros;

    public Viaje(String nombreViaje, String origen, String destino, Tren tren, Set<Pasajero> pasajeros) {
        this.nombreViaje = nombreViaje;
        this.origen = origen;
        this.destino = destino;
        this.tren = tren;
        this.pasajeros = pasajeros;
    }

    @Override
    public String toString() {
        return "Viaje {" +
               "\n  nombre = '" + nombreViaje + '\'' +
               ",\n  origen = '" + origen + '\'' +
               ",\n  destino = '" + destino + '\'' +
               ",\n  tren = " + tren +
               ",\n  pasajeros = " + pasajeros +
               "\n}";
    }
}