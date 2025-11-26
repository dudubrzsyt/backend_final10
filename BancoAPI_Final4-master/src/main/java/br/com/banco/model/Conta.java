package br.com.banco.model;

import javax.persistence.*;

@Entity
public class Conta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numero;
    private Double saldo;

    public Conta() {}

    public Conta(String numero, Double saldo) {
        this.numero = numero;
        this.saldo = saldo;
    }

    public Long getId() { return id; }
    public String getNumero() { return numero; }
    public Double getSaldo() { return saldo; }

    public void setId(Long id) { this.id = id; }
    public void setNumero(String numero) { this.numero = numero; }
    public void setSaldo(Double saldo) { this.saldo = saldo; }

    public Object getTipo() {
        return null;
    }

    public void setTipo(Object tipo) {

    }
}
