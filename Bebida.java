public abstract class Bebida {
    protected int codigo;
    protected String nome;
    protected int conteudoML;
    protected double preco;
    protected int quantidade;

    public Bebida(int codigo, String nome, int conteudoML, double preco, int quantidade) {
        this.codigo = codigo;
        this.nome = nome;
        this.conteudoML = conteudoML;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public void compraBebida(int qtd) {
        quantidade += qtd;
    }

    public abstract boolean vendeBebida(int qtd, Cliente cliente);

    public int getCodigo() {
        return codigo;
    }

    @Override
    public String toString() {
        return codigo + " - " + nome + " | " + conteudoML +
               " ml | R$ " + preco + " | Estoque: " + quantidade;
    }
}
