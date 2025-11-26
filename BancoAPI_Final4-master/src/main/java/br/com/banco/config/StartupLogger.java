package br.com.banco.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

@Component
public class StartupLogger implements ApplicationListener<ApplicationReadyEvent> {

    @Value("${server.port}")
    private String serverPort;

    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        System.out.println("\n============================================");
        System.out.println("🚀 Servidor rodando na porta " + serverPort);
        System.out.println("➡️  Acesse: http://localhost:" + serverPort);
        System.out.println("============================================\n");
    }
}
