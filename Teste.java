package portifolio.financeiro;

public class Teste {

    public static void main(String[] args) {

        Ativo ativo = new Ativo(
            "PETR4",
            "Ação",
            10,
            30.00,
            35.00
        );

        System.out.println("Ativo: " + ativo.getNome());
        System.out.println("Tipo: " + ativo.getTipo());

        System.out.println("Valor investido: R$ " + ativo.calcularValorInvestido());
        System.out.println("Valor atual: R$ " + ativo.calcularValorAtual());
        System.out.println("Lucro: R$ " + ativo.calcularLucro());
    }
}
