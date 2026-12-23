package portifolio.financeiro;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Properties;

public class Carteira {

    private final ArrayList<Ativo> ativos = new ArrayList<>();

    private final Path arquivo = Paths.get("carteira.properties");

    private final NumberFormat moeda = NumberFormat.getCurrencyInstance(
            new Locale("pt", "BR"));

    public Carteira() {
        carregarAtivos();
    }

    public void adicionarAtivo(Ativo ativo) {
        if (ativo == null) {
            throw new IllegalArgumentException("Informe um ativo válido.");
        }

        validarAtivo(ativo);
        ativos.add(ativo);

        try {
            salvarAtivos();
        } catch (IOException e) {
            ativos.remove(ativos.size() - 1);

            throw new IllegalStateException(
                    "Não foi possível salvar o ativo.", e);
        }
    }

    public void listarAtivos() {
        System.out.println("===== ATIVOS DA CARTEIRA =====");

        if (ativos.isEmpty()) {
            System.out.println("Nenhum ativo cadastrado.");
            return;
        }

        for (Ativo ativo : ativos) {
            exibirAtivo(ativo);
        }
    }

    private void exibirAtivo(Ativo ativo) {
        System.out.println("Ativo: " + ativo.getNome());
        System.out.println("Tipo: " + ativo.getTipo());
        System.out.println("Quantidade: " + ativo.getQuantidade());

        System.out.println("Preço de compra: "
                + moeda.format(ativo.getPrecoCompra()));

        System.out.println("Preço atual: "
                + moeda.format(ativo.getPrecoAtual()));

        System.out.println("Valor investido: "
                + moeda.format(ativo.calcularValorInvestido()));

        System.out.println("Valor atual: "
                + moeda.format(ativo.calcularValorAtual()));

        System.out.println("Lucro/prejuízo: "
                + moeda.format(ativo.calcularLucro()));

        System.out.println("-------------------------");
    }

    public double calcularPatrimonio() {
        double total = 0;

        for (Ativo ativo : ativos) {
            total += ativo.calcularValorAtual();
        }

        return total;
    }

    public double calcularLucroTotal() {
        double total = 0;

        for (Ativo ativo : ativos) {
            total += ativo.calcularLucro();
        }

        return total;
    }

    public boolean atualizarPreco(String nome, double novoPreco) {
        validarNumero(novoPreco, "Preço atual");

        int indice = localizarAtivoUnico(nome);

        if (indice == -1) {
            return false;
        }

        Ativo ativo = ativos.get(indice);
        double precoAnterior = ativo.getPrecoAtual();

        ativo.setPrecoAtual(novoPreco);

        try {
            salvarAtivos();
        } catch (IOException e) {
            ativo.setPrecoAtual(precoAnterior);

            throw new IllegalStateException(
                    "Não foi possível salvar a atualização.", e);
        }

        return true;
    }

    public boolean removerAtivo(String nome) {
        int indice = localizarAtivoUnico(nome);

        if (indice == -1) {
            return false;
        }

        Ativo removido = ativos.remove(indice);

        try {
            salvarAtivos();
        } catch (IOException e) {
            ativos.add(indice, removido);

            throw new IllegalStateException(
                    "Não foi possível salvar a remoção.", e);
        }

        return true;
    }

    private int localizarAtivoUnico(String nome) {
        validarNomeBusca(nome);

        int indiceEncontrado = -1;

        for (int i = 0; i < ativos.size(); i++) {
            if (ativos.get(i).getNome()
                    .equalsIgnoreCase(nome.trim())) {

                if (indiceEncontrado != -1) {
                    throw new IllegalArgumentException(
                            "Há vários ativos com esse nome. "
                            + "A operação precisa de um nome único.");
                }

                indiceEncontrado = i;
            }
        }

        return indiceEncontrado;
    }

    public void buscarAtivo(String nome) {
        validarNomeBusca(nome);

        String busca = nome.trim().toLowerCase(Locale.ROOT);
        boolean encontrou = false;

        System.out.println("===== RESULTADO DA BUSCA =====");

        for (Ativo ativo : ativos) {
            if (ativo.getNome().toLowerCase(Locale.ROOT)
                    .contains(busca)) {

                exibirAtivo(ativo);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum ativo encontrado.");
        }
    }

    public void exibirResumo() {
        double totalInvestido = 0;

        for (Ativo ativo : ativos) {
            totalInvestido += ativo.calcularValorInvestido();
        }

        double patrimonio = calcularPatrimonio();
        double lucro = calcularLucroTotal();

        System.out.println();
        System.out.println("===== RESUMO DA CARTEIRA =====");
        System.out.println("Ativos cadastrados: " + ativos.size());

        System.out.println("Total investido: "
                + moeda.format(totalInvestido));

        System.out.println("Patrimônio atual: "
                + moeda.format(patrimonio));

        System.out.println("Lucro/prejuízo: "
                + moeda.format(lucro));

        if (totalInvestido > 0) {
            double rentabilidade = lucro / totalInvestido * 100;

            System.out.printf(
                    new Locale("pt", "BR"),
                    "Rentabilidade: %.2f%%%n",
                    rentabilidade);
        } else {
            System.out.println(
                    "Rentabilidade: não calculável sem valor investido.");
        }

        System.out.println("=============================");
    }

    private void validarNomeBusca(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Informe o nome do ativo.");
        }
    }

    private void validarNumero(double valor, String campo) {
        if (!Double.isFinite(valor) || valor < 0) {
            throw new IllegalArgumentException(
                    campo + " deve ser um número válido "
                    + "maior ou igual a zero.");
        }
    }

    private void validarAtivo(Ativo ativo) {
        if (ativo.getNome() == null
                || ativo.getNome().trim().isEmpty()
                || ativo.getTipo() == null
                || ativo.getTipo().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Nome e tipo devem ser preenchidos.");
        }

        validarNumero(ativo.getQuantidade(), "Quantidade");

        if (ativo.getQuantidade() == 0) {
            throw new IllegalArgumentException(
                    "A quantidade deve ser maior que zero.");
        }

        validarNumero(ativo.getPrecoCompra(), "Preço de compra");
        validarNumero(ativo.getPrecoAtual(), "Preço atual");
    }

    private void salvarAtivos() throws IOException {
        Properties dados = new Properties();

        dados.setProperty("total", String.valueOf(ativos.size()));

        for (int i = 0; i < ativos.size(); i++) {
            Ativo ativo = ativos.get(i);
            String chave = "ativo." + i + ".";

            dados.setProperty(chave + "nome", ativo.getNome());
            dados.setProperty(chave + "tipo", ativo.getTipo());

            dados.setProperty(chave + "quantidade",
                    String.valueOf(ativo.getQuantidade()));

            dados.setProperty(chave + "precoCompra",
                    String.valueOf(ativo.getPrecoCompra()));

            dados.setProperty(chave + "precoAtual",
                    String.valueOf(ativo.getPrecoAtual()));
        }

        Path temporario = Paths.get("carteira.properties.tmp");

        try (Writer writer = Files.newBufferedWriter(
                temporario, StandardCharsets.UTF_8)) {

            dados.store(writer, "Portfolio financeiro");
        }

        Files.move(
                temporario,
                arquivo,
                StandardCopyOption.REPLACE_EXISTING);
    }

    private void carregarAtivos() {
        if (Files.notExists(arquivo)) {
            return;
        }

        Properties dados = new Properties();
        ArrayList<Ativo> carregados = new ArrayList<>();

        try (Reader reader = Files.newBufferedReader(
                arquivo, StandardCharsets.UTF_8)) {

            dados.load(reader);

            int total = Integer.parseInt(
                    lerPropriedade(dados, "total"));

            if (total < 0) {
                throw new IllegalArgumentException(
                        "Quantidade de cadastros inválida.");
            }

            for (int i = 0; i < total; i++) {
                String chave = "ativo." + i + ".";

                String nome = lerPropriedade(dados, chave + "nome");
                String tipo = lerPropriedade(dados, chave + "tipo");

                double quantidade = Double.parseDouble(
                        lerPropriedade(dados, chave + "quantidade"));

                double precoCompra = Double.parseDouble(
                        lerPropriedade(dados, chave + "precoCompra"));

                double precoAtual = Double.parseDouble(
                        lerPropriedade(dados, chave + "precoAtual"));

                Ativo ativo = new Ativo(
                        nome, tipo, quantidade, precoCompra, precoAtual);

                validarAtivo(ativo);
                carregados.add(ativo);
            }

            ativos.addAll(carregados);

        } catch (IOException | IllegalArgumentException e) {
            throw new IllegalStateException(
                    "Não foi possível carregar a carteira. "
                    + "Verifique o arquivo carteira.properties.", e);
        }
    }

    private String lerPropriedade(Properties dados, String chave) {
        String valor = dados.getProperty(chave);

        if (valor == null) {
            throw new IllegalArgumentException(
                    "Campo ausente no arquivo: " + chave);
        }

        return valor;
    }
}