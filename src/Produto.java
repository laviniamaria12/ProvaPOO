public class Produto {
    private String nome;
    private String descricao;
    private double valorUnitario;
    private int quantidadeEstoque;
    private String categoria;
    private String subcategoria;
    private Fabricante fabricante;

    public Produto(String nome, String descricao, double valorUnitario, int quantidadeEstoque, 
                   String categoria, String subcategoria, Fabricante fabricante) {            
        this.nome = nome;
        this.descricao = descricao;
        this.valorUnitario = valorUnitario;
        this.quantidadeEstoque = quantidadeEstoque;
        this.categoria = categoria;
        this.subcategoria = subcategoria;
        this.fabricante = fabricante;
    }

    public double getValorUnitario() {
        return this.valorUnitario;
    }

    public void reduzirEstoque(int qtd) {
        this.quantidadeEstoque -= qtd;
    }
}

