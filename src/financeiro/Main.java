package financeiro;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorFinanceiro gerenciador = new GerenciadorFinanceiro();
        int opcao = 0;

        while (opcao != 4) {
            System.out.println("\n=== CONTROLE FINANCEIRO ===");
            System.out.println("1. Adicionar Receita");
            System.out.println("2. Adicionar Despesa");
            System.out.println("3. Ver Extrato e Saldo");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas números válidos!");
                continue;
            }

            switch (opcao) {
                case 1:
                case 2:
                    String tipo = (opcao == 1) ? "RECEITA" : "DESPESA";
                    System.out.print("Descrição (ex: Salário, Mercado): ");
                    String desc = scanner.nextLine();

                    System.out.print("Categoria (ex: Trabalho, Alimentação): ");
                    String cat = scanner.nextLine();

                    System.out.print("Valor (ex: 150.50): ");
                    try {
                        double valor = Double.parseDouble(scanner.nextLine().replace(",", "."));
                        if (valor <= 0) {
                            System.out.println("O valor deve ser maior que zero.");
                            break;
                        }
                        gerenciador.adicionar(new Transacao(desc, valor, tipo, cat));
                        System.out.println(tipo + " registrada e salva em 'extrato.csv'!");
                    } catch (NumberFormatException e) {
                        System.out.println("Valor inválido! Operação cancelada.");
                    }
                    break;

                case 3:
                    System.out.println("\n--- EXTRATO ---");
                    if (gerenciador.listarTodas().isEmpty()) {
                        System.out.println("Nenhuma movimentação registrada.");
                    } else {
                        for (Transacao t : gerenciador.listarTodas()) {
                            System.out.println(t);
                        }
                    }
                    System.out.printf("SALDO ATUAL: R$ %.2f%n", gerenciador.calcularSaldo());
                    break;

                case 4:
                    System.out.println("Encerrando... Seus dados estão salvos em 'extrato.csv'.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }
        scanner.close();
    }
}
