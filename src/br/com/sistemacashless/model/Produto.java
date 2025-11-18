package br.com.sistemacashless.model;

public class Produto {
    private String nome;
    private double preco;
    private Categoria tipo;

    // --- Construtor ---
    public Produto(String nome, double preco, Categoria tipo) {
        this.nome = nome;
        this.preco = preco;
        this.tipo = tipo;
    }

    // --- Getters ---

    public String getNome() {
        return nome;
    }

    public Categoria getTipo() {
        return tipo;
    }

    public double getPreco() {
        return preco;
    }
}
