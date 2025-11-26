package br.com.banco.controller;

import br.com.banco.model.Conta;
import br.com.banco.repository.ContaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/contas")
public class ContaController {


    private final ContaRepository contaRepository;

    public ContaController(ContaRepository contaRepository) {
        this.contaRepository = contaRepository;
    }

    @GetMapping
    public List<Conta> listar() {
        return contaRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Conta> buscar(@PathVariable Long id) {
        Optional<Conta> c = contaRepository.findById(id);
        return c.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Conta> criar(@RequestBody Conta conta) {
        Conta saved = contaRepository.save(conta);
        return ResponseEntity.ok(saved);
    }

    // Exemplo de rota de transferência simples (ajuste conforme sua lógica)
    @PostMapping("/transferencia")
    public ResponseEntity<?> transferencia(@RequestParam String origemNumero, @RequestParam String destinoNumero, @RequestParam double valor) {
        // Implementação simples: encontrar contas, deduzir, creditar
        Optional<Conta> origem = contaRepository.findByNumero(origemNumero);
        Optional<Conta> destino = contaRepository.findByNumero(destinoNumero);
        if (origem.isEmpty() || destino.isEmpty()) {
            return ResponseEntity.badRequest().body("Conta não encontrada");
        }
        Conta o = origem.get();
        Conta d = destino.get();
        if (o.getSaldo() < valor) {
            return ResponseEntity.badRequest().body("Saldo insuficiente");
        }
        o.setSaldo(o.getSaldo() - valor);
        d.setSaldo(d.getSaldo() + valor);
        contaRepository.save(o);
        contaRepository.save(d);
        return ResponseEntity.ok("Transferência realizada");
    }
}
