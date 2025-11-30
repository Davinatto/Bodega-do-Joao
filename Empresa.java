public class Empresa {
    private String nome;
    private String cnpj;

    public Empresa(String nome, String cnpj) {
        this.nome = nome;
        this.cnpj = cnpj;
    }

    @Override
    public String toString() {
        return "Bodega: " + nome + " | CNPJ: " + cnpj;
    }
}
