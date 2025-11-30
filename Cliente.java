public class Cliente {
    private int codigo;
    private String nome;
    private String cpf;
    private boolean maiorIdade;
    private boolean podeFiado;

    public Cliente(int codigo, String nome, String cpf, boolean maiorIdade, boolean podeFiado) {
        this.codigo = codigo;
        this.nome = nome;
        this.cpf = cpf;
        this.maiorIdade = maiorIdade;
        this.podeFiado = podeFiado;
    }

    public boolean getMaiorIdade() {
        return maiorIdade;
    }

    public boolean getPodeFiado() {
        return podeFiado;
    }

    public int getCodigo() {
        return codigo;
    }

    @Override
    public String toString() {
        return "Cliente: " + codigo + " | " + nome + " | CPF: " + cpf +
               " | Maior de idade: " + maiorIdade + " | Fiado: " + podeFiado;
    }
}
