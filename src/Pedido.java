import java.util.ArrayList;
import java.util.Date;

public class Pedido {
    private Cliente cliente;
    private Vendedor vendedor;
    private FormaPagamento formaPagamento;
    private ArrayList<ItemPedido> itens = new ArrayList<>();
    private Date data = new Date();
    private String status = "EM APROVACAO";

    public Pedido(Cliente cliente, Vendedor vendedor, FormaPagamento formaPagamento) {
        this.cliente = cliente;
        this.vendedor = vendedor;
        this.formaPagamento = formaPagamento;
    }

    public void adicionarItem(Produto produto, int qtd) {
        itens.add(new ItemPedido(produto, qtd));
        produto.reduzirEstoque(qtd);
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemPedido i : itens) total += i.getSubtotal();
        return total;
    }

    public void aprovar() {
        status = "APROVADO";
    }

    public void finalizar() {
        status = "FINALIZADO";
    }
}
