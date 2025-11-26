package br.com.banco.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class ErroHandler {

    @ExceptionHandler(SaldoInsuficienteException.class)
    public ResponseEntity<Map<String, Object>> handleSaldoInsuficiente(SaldoInsuficienteException ex) {
        Map<String, Object> resposta = new HashMap<>();
        resposta.put("erro", "Saldo insuficiente");
        resposta.put("mensagem", ex.getMessage());
        resposta.put("timestamp", LocalDateTime.now());
        System.out.println("\u001B[31m⚠️ ERRO: " + ex.getMessage() + "\u001B[0m");
        return new ResponseEntity<>(resposta, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeral(Exception ex) {
        Map<String, Object> resposta = new HashMap<>();
        resposta.put("erro", "Erro interno");
        resposta.put("mensagem", ex.getMessage());
        resposta.put("timestamp", LocalDateTime.now());
        System.out.println("\u001B[31m❌ ERRO GERAL: " + ex.getMessage() + "\u001B[0m");
        return new ResponseEntity<>(resposta, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
