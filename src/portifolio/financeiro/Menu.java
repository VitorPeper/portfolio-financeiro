package portifolio.financeiro;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class Menu {

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);

        Carteira carteira;

        try {
            carteira = new Carteira();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
            return;
        }

        NumberFormat moeda = NumberFormat.getCurrencyInstance(
                new Locale("pt", "BR"));

        int opcao = 0;

        while (opcao != 5) {
            System.out.println();
            System.out.println("================================");
            System.out.println("       PORTFÓLIO FINANCEIRO");
            System.out.println("================================");
            System.out.println("1 - Adicionar ativo");
            System.out.println("2 - Listar ativos");
            System.out.println("3 - Ver patrimônio");
            System.out.println("4 - Ver lucro total");
            System.out.println("5 - Sair");
            System.out.println("6 - Atualizar preço de um ativo");
            System.out.println("7 - Remover ativo");
            System.out.println("8 - Ver resumo da carteira");
            System.out.println("9 - Buscar ativo pelo nome");
            System.out.println("================================");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite o número de uma opção.");
                continue;
            }

            try {
                switch (opcao) {
                    case 1: {
                        System.out.print("Digite o nome do ativo: ");
                        String nome = scanner.nextLine().trim();

                        System.out.print("Digite o tipo do ativo: ");
                        String tipo = scanner.nextLine().trim();

                        if (nome.isEmpty() || tipo.isEmpty()) {
                            System.out.println(
                                    "Nome e tipo devem ser preenchidos.");
                            break;
                        }

                        double quantidade = lerNumero(
                                scanner, "Digite a quantidade: ");

                        if (quantidade == 0) {
                            System.out.println(
                                    "A quantidade deve ser maior que zero.");
                            break;
                        }

                        double precoCompra = lerNumero(
                                scanner, "Digite o preço de compra: ");

                        double precoAtual = lerNumero(
                                scanner, "Digite o preço atual: ");

                        Ativo ativo = new Ativo(
                                nome,
                                tipo,
                                quantidade,
                                precoCompra,
                                precoAtual);

                        carteira.adicionarAtivo(ativo);

                        System.out.println(
                                "Ativo adicionado com sucesso!");
                        break;
                    }

                    case 2: {
                        carteira.listarAtivos();
                        break;
                    }

                    case 3: {
                        System.out.println("Patrimônio atual: "
                                + moeda.format(
                                        carteira.calcularPatrimonio()));
                        break;
                    }

                    case 4: {
                        System.out.println("Lucro total: "
                                + moeda.format(
                                        carteira.calcularLucroTotal()));
                        break;
                    }

                    case 5: {
                        System.out.println("Programa encerrado.");
                        break;
                    }

                    case 6: {
                        System.out.print(
                                "Digite o nome do ativo a atualizar: ");
                        String nome = scanner.nextLine().trim();

                        if (nome.isEmpty()) {
                            System.out.println(
                                    "Informe o nome do ativo.");
                            break;
                        }

                        double novoPreco = lerNumero(
                                scanner, "Digite o novo preço atual: ");

                        if (carteira.atualizarPreco(nome, novoPreco)) {
                            System.out.println(
                                    "Preço atualizado e salvo com sucesso!");
                        } else {
                            System.out.println("Ativo não encontrado.");
                        }

                        break;
                    }

                    case 7: {
                        System.out.print(
                                "Digite o nome do ativo a remover: ");
                        String nome = scanner.nextLine().trim();

                        if (nome.isEmpty()) {
                            System.out.println(
                                    "Informe o nome do ativo.");
                            break;
                        }

                        System.out.print(
                                "Confirma a remoção de "
                                + nome + "? (S/N): ");

                        String confirmacao = scanner.nextLine().trim();

                        if (!confirmacao.equalsIgnoreCase("S")) {
                            System.out.println("Remoção cancelada.");
                            break;
                        }

                        if (carteira.removerAtivo(nome)) {
                            System.out.println(
                                    "Ativo removido e alteração salva com sucesso!");
                        } else {
                            System.out.println("Ativo não encontrado.");
                        }

                        break;
                    }

                    case 8: {
                        carteira.exibirResumo();
                        break;
                    }

                    default: {
                        System.out.println("Opção inválida.");
                        break;
                    }
                    
                    case 9: {
                        System.out.print("Digite o nome ou parte do nome do ativo: ");
                        String nome = scanner.nextLine().trim();

                        carteira.buscarAtivo(nome);
                        break;
                    }
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private double lerNumero(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);

            String entrada = scanner.nextLine().trim()
                    .replace(',', '.');

            try {
                double valor = Double.parseDouble(entrada);

                if (Double.isFinite(valor) && valor >= 0) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // Solicita o número novamente.
            }

            System.out.println(
                    "Digite um número maior ou igual a zero, "
                    + "sem separador de milhar. Exemplo: 85000,50");
        }
    }
}