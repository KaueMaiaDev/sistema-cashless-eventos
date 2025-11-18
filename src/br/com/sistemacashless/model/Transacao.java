package br.com.sistemacashless.model;


/**
 * Representa um registro único de movimentação financeira (extrato).
 * Pode ser uma recarga ou uma compra realizada.
 */
public class Transacao {
    private String descricao;
    private double valor;

    /**
     * Cria um novo registro de transação.
     *
     * @param descricao O texto explicando o que foi feito.
     * @param valor O valor envolvido na operação.
     */
    public Transacao(String descricao, double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }

    // --- Getters ---
    public String getDescricao() {
        return descricao;
    }

    public double getValor() {
        return valor;
    }
}
