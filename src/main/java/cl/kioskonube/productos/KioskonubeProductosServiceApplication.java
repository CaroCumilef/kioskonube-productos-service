package cl.kioskonube.productos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class KioskonubeProductosServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(KioskonubeProductosServiceApplication.class, args);
    }
}
