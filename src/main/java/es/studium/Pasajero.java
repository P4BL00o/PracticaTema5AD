package es.studium;

public class Pasajero {
    private String nombrePasajero;
    private int asientoPasajero;

    public Pasajero(String nombrePasajero, int asientoPasajero) {
        this.nombrePasajero = nombrePasajero;
        this.asientoPasajero = asientoPasajero;
    }

    @Override
    public String toString() {
        return "\n    Pasajero {" +
               "\n        nombre = '" + nombrePasajero + '\'' +
               ",\n        asiento = " + asientoPasajero +
               "\n    }";
    }
}