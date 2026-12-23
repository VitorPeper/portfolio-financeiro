package portifolio.financeiro;

public class Ativo {

    private String nome;
    private String tipo;
    private double quantidade;
    private double precoCompra;
    private double precoAtual;

    public Ativo(String nome, String tipo, double quantidade, double precoCompra, double precoAtual) {
        this.nome = nome;
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.precoCompra = precoCompra;
        this.precoAtual = precoAtual;
    }

    public double calcularValorInvestido() {
        return quantidade * precoCompra;
    }

    public double calcularValorAtual() {
        return quantidade * precoAtual;
    }

    public double calcularLucro() {
        return calcularValorAtual() - calcularValorInvestido();
    }

    public String getNome() {
        return nome;
    }


    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    public String getTipo() {
        return tipo;
    }

    public double getQuantidade() {
        return quantidade;
    }

    public double getPrecoCompra() {
        return precoCompra;
    }

    public double getPrecoAtual() {
        return precoAtual;
    }public void setPrecoAtual(double precoAtual) {
        if (!Double.isFinite(precoAtual) || precoAtual < 0) {
            throw new IllegalArgumentException(
                    "O preço deve ser um número válido, maior ou igual a zero.");
        }

        this.precoAtual = precoAtual;
    }
}
