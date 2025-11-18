package br.com.sistemacashless.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa o cartão de consumo do cliente (Comanda).
 * Gerencia o saldo principal (recargas) e o saldo de bônus (cashback).
 */
public class CartaoConsumo {

    private int numeroID;
    private double saldo;       // Saldo principal
    private double saldoBonus;  // Saldo ganho via cashback

    // Lista para guardar o extrato
    private List<Transacao> extrato;

    /**
     * Inicializa um novo cartão com os saldos zerados.
     * @param numeroID O número identificador da comanda/cartão.
     */
    public CartaoConsumo(int numeroID) {
        this.numeroID = numeroID;
        this.saldo = 0.0;
        this.saldoBonus = 0.0;

        //Criamos a lista vazia
        this.extrato = new ArrayList<>();
    }

    // --- Getters ---
    public double getSaldo() {
        return saldo;
    }

    public double getSaldoBonus() {
        return saldoBonus;
    }

    /**
     * Realiza uma recarga de créditos no cartão.
     * @param valor O valor em reais a ser adicionado.
     */
    public void carregar(double valor) {
        this.saldo += valor;

        // Registra a operação de recarga no histórico
        this.extrato.add(new Transacao("Recarga", valor));
    }

    /**
     * Processa a compra utilizando lógica de pagamento híbrido.
     * Prioridade de débito: Saldo Bônus -> Saldo Real.
     *
     * @param produto O item a ser adquirido.
     */
    public void consumir(Produto produto) {
        double preco = produto.getPreco();

        // Validação de fundos (saldo total)
        if ((this.saldo + this.saldoBonus) >= preco) {

            double valorParaPagar = preco; //

            // Prioriza o débito no saldo Bônus
            if (this.saldoBonus > 0) {
                if (this.saldoBonus >= valorParaPagar) {
                    // Caso A: O bônus paga tudo
                    this.saldoBonus -= valorParaPagar;
                    valorParaPagar = 0; // Dívida quitada
                } else {
                    // Caso B: O bônus paga uma parte
                    valorParaPagar -= this.saldoBonus; // Abate o valor
                    this.saldoBonus = 0; // Zerou o bônus
                }
            }

            // Debida o valor remanescente no Saldo Real
            if (valorParaPagar > 0) {
                this.saldo -= valorParaPagar;
            }

            // Registro da Transação
            this.extrato.add(new Transacao("Compra: " + produto.getNome(), preco));

            // Cálculo e crédito de Cashback
            double cashback = 0.0;

            if (produto.getTipo() == Categoria.BEBIDA) {
                cashback = preco * 0.10;
            } else if (produto.getTipo() == Categoria.COMIDA) {
                cashback = preco * 0.05;
            } else if (produto.getTipo() == Categoria.SOUVENIR) {
                cashback = preco * 0.02;
            }

            if (cashback > 0) {
                this.saldoBonus += cashback;
                System.out.println("Cashback gerado: R$" + String.format("%.2f", cashback));
            }

            // Feedback Operacional
            System.out.println("Compra realizada: " + produto.getNome());
            System.out.println("Novo Saldo Total: R$ " + String.format("%.2f", this.saldo));
            System.out.println("Novo Saldo Bônus: R$ " + String.format("%.2f", this.saldoBonus));

        } else {
            System.out.println("Saldo insuficiente (Total + Bônus)");
        }
    }

    public void imprimirExtrato() {
        System.out.println("\n--- Extrato de Movimentações ---");

        // Para cada 'Transação t' dentro da lista 'extrato'
        for (Transacao t: this.extrato) {
            System.out.println(t.getDescricao() + "- R$ " + t.getValor());
        }
        System.out.println("-------------------------------");
    }
}