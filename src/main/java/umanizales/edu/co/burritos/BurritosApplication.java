package umanizales.edu.co.burritos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BurritosApplication {
    public static void main(String[] args) {
        SpringApplication.run(BurritosApplication.class, args);
        System.out.println("¡Hola Mundo! La aplicación Burritos está en marcha.");
    }
}
