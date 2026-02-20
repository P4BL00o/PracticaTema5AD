package es.studium;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;



@SpringBootApplication
public class Principal {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(Principal.class, args);

        Viaje viaje = context.getBean(Viaje.class);

        System.out.println("El bean  " + viaje + " se ha creado correctamente.");
    }
}