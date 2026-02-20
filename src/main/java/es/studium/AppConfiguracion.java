package es.studium;

import java.util.Arrays;
import java.util.HashSet;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;



@Configuration
public class AppConfiguracion {

    @Bean
    public Tripulacion tripulante1() {
        return new Tripulacion("Victor", "maquinista");
    }

    @Bean
    public Tren tren() {
        return new Tren("Talgo 747", 100, Arrays.asList(tripulante1()));
    }

    @Bean
    public Pasajero pasajero1() {
        return new Pasajero("Pablo Gautier", 14);
    }

    @Bean
    public Viaje viaje() {
        return new Viaje(
                "Excursión por Ávila y Segovia",
                "Sevilla",
                "Ávila",
                tren(),
                new HashSet<>(Arrays.asList(pasajero1()))
        );
    }
}