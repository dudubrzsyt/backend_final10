package br.com.banco;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BancoApiApplication {

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(BancoApiApplication.class);
        app.setBanner((environment, sourceClass, out) -> {
            out.println("===============================================");
            out.println("   SERVIDOR RODANDO NA PORTA: " + environment.getProperty("server.port"));
            out.println();
            out.println("   Abra no navegador:");
            out.println("   http://localhost:" + environment.getProperty("server.port"));
            out.println("===============================================");
        });
        app.run(args);
    }
}
