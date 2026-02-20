package es.studium;

import java.util.List;

public class Tren {
    private String modelo;
    private int numeroAsientosTren;
    private List<Tripulacion> tripulacion;

    public Tren(String modelo, int numeroAsientosTren, List<Tripulacion> tripulacion) {
        this.modelo = modelo;
        this.numeroAsientosTren = numeroAsientosTren;
        this.tripulacion = tripulacion;
    }

    @Override
    public String toString() {
        return "\n  Tren {" +
               "\n      modelo = '" + modelo + '\'' +
               ",\n      numeroAsientos = " + numeroAsientosTren +
               ",\n      tripulacion = " + tripulacion +
               "\n  }";
    }
}