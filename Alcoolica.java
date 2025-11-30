public class Alcoolica extends Bebida {
    private double teorAlcoolico;

    public Alcoolica(int codigo, String nome, int conteudoML, double preco, int quantidade, double teorAlcoolico) {
        super(codigo, nome, conteudoML, preco, quantidade);
        this.teorAlcoolico = teorAlcoolico;
    }

    @Override
    public boolean vendeBebida(int qtd, Cliente cliente) {
        if (!cliente.getMaiorIdade()) {
            System.out.println("Venda negada! Cliente menor de idade.");
            return false;
        }
        if (quantidade < qtd) {
            System.out.println("Estoque insuficiente!");
            return false;
        }
        quantidade -= qtd;
        return true;
    }

    @Override
    public String toString() {
        return super.toString() + " | Teor: " + teorAlcoolico + "%";
    }
}
