package br.com.sistemacashless;

import br.com.sistemacashless.model.CartaoConsumo;
import br.com.sistemacashless.model.Categoria;
import br.com.sistemacashless.model.Produto;

import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Gerador do ID
        java.util.Random gerador = new java.util.Random();

        System.out.println("--- Sistema Cashless Iniciado ---");

        // Configuração Inicial: Produtos da loja
        Produto p1 = new Produto("Cerveja IPA", 18.00, Categoria.BEBIDA);
        Produto p2 = new Produto("Água Mineral", 5.00, Categoria.BEBIDA);
        Produto p3 = new Produto("Gin Tônica", 35.00, Categoria.BEBIDA);

        Produto p4 = new Produto("Espetinho", 15.00, Categoria.COMIDA);
        Produto p5 = new Produto("Burger Artesanal", 45.00, Categoria.COMIDA);

        Produto p6 = new Produto("Copo Eco", 10.00, Categoria.SOUVENIR);
        Produto p7 = new Produto("Boné do Evento", 80.00, Categoria.SOUVENIR);

        // Geração automática do ID
        System.out.println("\n...Gerando nova comanda...");

        // Gera o ID da comanda para a sessão atual
        int idCard = gerador.nextInt(9000) + 1000;

        CartaoConsumo cliente = new CartaoConsumo(idCard);

        System.out.println("✅ Cartão Ativado! O número da sua comanda é: #" + idCard);
        System.out.println("Bem-vindo ao Evento!");

        // Menu Principal
        while (true) {
            try {
                System.out.println("\n--- MENU PRINCIPAL ---");
                System.out.println("1. Consultar Saldo");
                System.out.println("2. Fazer recarga (PIX/Dinheiro)");
                System.out.println("3. Comprar item");
                System.out.println("4. Ver Extrato");
                System.out.println("5. Sair");
                System.out.print("Escolha uma opção: ");

                int opcao = sc.nextInt();

                switch (opcao) {
                    case 1: // Consultar Saldo
                        System.out.println("--------------------------------");
                        System.out.println("Saldo Real:  R$ " + cliente.getSaldo());
                        System.out.println("Saldo Bônus:  R$ " + cliente.getSaldoBonus());
                        System.out.println("--------------------------------");
                        break;

                    case 2: // Recarga
                        System.out.print("Digite o valor da recarga: R$ ");
                        double valorRecarga = sc.nextDouble();
                        cliente.carregar(valorRecarga);
                        System.out.println("Recarga efetuada com sucesso!");
                        break;

                    case 3: // Comprar
                        System.out.println("\n--- LOJA DO EVENTO ---");
                        System.out.println("--- Bebidas (10% Cashback) ---");
                        System.out.println("1. " + p1.getNome() + " - R$ " + p1.getPreco());
                        System.out.println("2. " + p2.getNome() + " - R$ " + p2.getPreco());
                        System.out.println("3. " + p3.getNome() + " - R$ " + p3.getPreco());

                        System.out.println("--- Comidas (5% Cashback) ---");
                        System.out.println("4. " + p4.getNome() + " - R$ " + p4.getPreco());
                        System.out.println("5. " + p5.getNome() + " - R$ " + p5.getPreco());

                        System.out.println("--- Souvenirs (2% Cashback) ---");
                        System.out.println("6. " + p6.getNome() + " - R$ " + p6.getPreco());
                        System.out.println("7. " + p7.getNome() + " - R$ " + p7.getPreco());

                        int escolhaProduto = sc.nextInt();

                        switch (escolhaProduto) {
                            case 1: cliente.consumir(p1); break;
                            case 2: cliente.consumir(p2); break;
                            case 3: cliente.consumir(p3); break;
                            case 4: cliente.consumir(p4); break;
                            case 5: cliente.consumir(p5); break;
                            case 6: cliente.consumir(p6); break;
                            case 7: cliente.consumir(p7); break;
                            
                            default: System.out.println("Produto inválido!");
                        }
                        break;

                    case 4:
                        cliente.imprimirExtrato();
                        break;

                    case 5: // Sair
                        System.out.println("Obrigado por usar o sistema Cahless. Bom evento!");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Opção Inválida!");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("❌ Erro: Você digitou um caractere inválido!");
                System.out.println("Por favor, digite apenas números.");
                sc.nextLine();
            }
        }
    }
}
