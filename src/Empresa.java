public class Empresa {
    private String cnpj;
    private String nomeFantasia;
    private String razaoSocial;
    private Endereco endereco;

    public Empresa(String cnpj, String nomeFantasia, String razaoSocial, Endereco endereco) {
        this.cnpj = cnpj;
        this.nomeFantasia = nomeFantasia;
        this.razaoSocial = razaoSocial;
        this.endereco = endereco;
    }
}
