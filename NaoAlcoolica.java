public class NaoAlcoolica extends Bebida {

    public NaoAlcoolica(int codigo, String nome, int conteudoML, double preco, int quantidade) {
        super(codigo, nome, conteudoML, preco, quantidade);
    }

    @Override
    public boolean vendeBebida(int qtd, Cliente cliente) {
        if (quantidade < qtd) {
            System.out.println("Estoque insuficiente!");
            return false;
        }
        quantidade -= qtd;
        return true;
    }
}
