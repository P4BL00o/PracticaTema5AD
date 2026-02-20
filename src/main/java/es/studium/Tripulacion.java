package es.studium;

public class Tripulacion {
    private String nombreTripulacion;
    private String cargo;

    public Tripulacion(String nombreTripulacion, String cargo) {
        this.nombreTripulacion = nombreTripulacion;
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return "\n    Tripulacion {" +
               "\n        nombre = '" + nombreTripulacion + '\'' +
               ",\n        cargo = '" + cargo + '\'' +
               "\n    }";
    }
}