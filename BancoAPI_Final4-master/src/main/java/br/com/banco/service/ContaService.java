package br.com.banco.service;

import br.com.banco.model.Conta;
import br.com.banco.repository.ContaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ContaService {

    private final ContaRepository repo;

    public ContaService(ContaRepository repo) {
        this.repo = repo;
    }

    public Conta criarConta(Conta c) {
        return repo.save(c);
    }

    public List<Conta> listarContas() {
        return repo.findAll();
    }

    public Conta atualizarConta(Long id, Conta nova) {
        Conta c = repo.findById(id).orElseThrow();
        c.setNumero(nova.getNumero());
        c.setSaldo(nova.getSaldo());
        c.setTipo(nova.getTipo());
        return repo.save(c);
    }

    public void excluirConta(Long id) {
        repo.deleteById(id);
    }

    public Conta depositar(Long id, Double valor) {
        Conta c = repo.findById(id).orElseThrow();
        c.setSaldo(c.getSaldo() + valor);
        return repo.save(c);
    }

    public Conta sacar(Long id, Double valor) {
        Conta c = repo.findById(id).orElseThrow();
        if (c.getSaldo() < valor) throw new RuntimeException("Saldo insuficiente.");
        c.setSaldo(c.getSaldo() - valor);
        return repo.save(c);
    }

    public Conta atualizar(Long id, Conta conta) {
        return conta;
    }

    public List<Conta> listar() {
        return List.of();
    }

    public Conta criar(Conta conta) {
        return conta;
    }

    public void deletar(Long id) {
    }


    // DTO interno para resposta da transferência
    public static class TransferResult {
        public String mensagem;
        public String contaOrigem;
        public String contaDestino;
        public Double valor;

        public TransferResult(String msg, String o, String d, Double v) {
            mensagem = msg;
            contaOrigem = o;
            contaDestino = d;
            valor = v;
        }
    }

    @Transactional
    public TransferResult transferir(Long idOrigem, Long idDestino, Double valor) {
        Conta origem = repo.findById(idOrigem).orElseThrow();
        Conta destino = repo.findById(idDestino).orElseThrow();

        if (origem.getSaldo() < valor) {
            throw new RuntimeException("Saldo insuficiente!");
        }

        origem.setSaldo(origem.getSaldo() - valor);
        destino.setSaldo(destino.getSaldo() + valor);

        repo.save(origem);
        repo.save(destino);

        return new TransferResult(
                "Transferência concluída com sucesso",
                origem.getNumero(),
                destino.getNumero(),
                valor
        );
    }
}
