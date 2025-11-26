package br.com.banco.config;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class ServerInfoLogger {

    @EventListener(ApplicationReadyEvent.class)
    public void logServerInfo() {
        String port = System.getProperty("server.port", "8080");

        System.out.println("\n==============================================");
        System.out.println("   SERVIDOR RODANDO NA PORTA: " + port);
        System.out.println("\n   Abra no navegador:");
        System.out.println("   http://localhost:" + port);
        System.out.println("==============================================\n");
    }
}
