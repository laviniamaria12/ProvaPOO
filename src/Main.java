public class Main {
    public static void main(String[] args) {

        Endereco e = new Endereco("Rua A", "100", "Centro", "Goiânia", "GO", "74000-000");
        Cliente c = new Cliente("111.222.333-44", "João", "6299999-9999", "10/10/2000", e);
        
        Fabricante f = new Fabricante("Samsung", "12.345.678/0001-00");
        Produto p = new Produto("Monitor", "Monitor 24 pol", 800.0, 50, "Eletrônico", "Informática", f);

        Vendedor v = new Vendedor("Carlos", "V001");
        FormaPagamento fp = new FormaPagamento("Pix");

        Pedido pedido = new Pedido(c, v, fp);
        pedido.adicionarItem(p, 2);

        System.out.println("Total do pedido: R$ " + pedido.calcularTotal());
    }
}
