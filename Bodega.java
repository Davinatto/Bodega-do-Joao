import java.util.*;
import java.io.*;

public class Bodega {

    private static Empresa empresa = new Empresa("Bodega Seu João", "12.345.678/0001-90");
    private static ArrayList<Cliente> clientes = new ArrayList<>();
    private static ArrayList<Bebida> bebidas = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opc;
        do {
            System.out.println("\n=========== MENU DA BODEGA ===========");
            System.out.println("1. Cadastrar bebida");
            System.out.println("2. Mostrar bebidas");
            System.out.println("3. Comprar bebida");
            System.out.println("4. Vender bebida");
            System.out.println("5. Cadastrar cliente");
            System.out.println("6. Mostrar clientes");
            System.out.println("7. Salvar dados em arquivo");
            System.out.println("8. Sair");
            System.out.print("Escolha: ");

            while (!sc.hasNextInt()) {
                System.out.print("Digite um número válido: ");
                sc.next();
            }
            opc = sc.nextInt();
            sc.nextLine();  //limpar o enter

            
            if(opc == 1){
                cadastrarBebida();
            }else{
                if(opc == 2){
                    mostrarBebidas();
                }else{
                    if(opc == 3){
                        comprarBebida();
                    }else{
                        if(opc == 4){
                            venderBebida();
                        }else{
                            if(opc == 5){
                                cadastrarCliente();
                            }else{
                                if(opc == 6){
                                    mostrarClientes();
                                }else{
                                    if(opc == 7){
                                        salvarArquivo();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        



        } while (opc != 8);

        System.out.println("Sistema encerrado.");
    }


    // Cadastros -----------

    private static void cadastrarBebida() {

        System.out.print("Código: ");
        int codigo = Integer.parseInt(sc.nextLine());

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Conteúdo (ml): ");
        int ml = Integer.parseInt(sc.nextLine());

        System.out.print("Preço: ");
        double preco = Double.parseDouble(sc.nextLine().replace(",", "."));

        System.out.print("Estoque inicial: ");
        int qtd = Integer.parseInt(sc.nextLine());

        // System.out.print("É alcoólica? (1=sim / 2=não): ");
        int tipo = 0;
        while(tipo != 2 && tipo != 1){
            System.out.print("É alcoólica? (1=sim / 2=não): ");
            tipo = Integer.parseInt(sc.nextLine());
            if(tipo != 1 && tipo != 2){
                System.out.println("Seleçao invalida!");
            }
        }
        

        Bebida b;

        if (tipo == 1) {
            System.out.print("Teor alcoólico (%): ");
            double teor = Double.parseDouble(sc.nextLine().replace(",", "."));
            b = new Alcoolica(codigo, nome, ml, preco, qtd, teor);
        } else {
            b = new NaoAlcoolica(codigo, nome, ml, preco, qtd);
        }

        bebidas.add(b);
        System.out.println("Bebida cadastrada com sucesso!");
    }


    private static void cadastrarCliente() {

        System.out.print("Codigo: ");
        int codigo = sc.nextInt();
        sc.nextLine();

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        System.out.print("Maior de idade? (1=sim, 0=nao): ");
        boolean maior = sc.nextInt() == 1;

        System.out.print("Pode comprar fiado? (1=sim, 0=nao): ");
        boolean fiado = sc.nextInt() == 1;

        clientes.add(new Cliente(codigo, nome, cpf, maior, fiado));
        System.out.println("Cliente cadastrado!");
    }


    // Mostrar ------

    private static void mostrarBebidas() {
        if (bebidas.isEmpty()) {
            System.out.println("Nenhuma bebida cadastrada.");
            return;
        }
        bebidas.forEach(System.out::println);
    }

    private static void mostrarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        clientes.forEach(System.out::println);
    }

    // Buscar - Comprar - Vender------

    private static Bebida buscarBebida(int codigo) {
        return bebidas.stream()
                .filter(b -> b.getCodigo() == codigo)
                .findFirst()
                .orElse(null);
    }

    private static void comprarBebida() {

        System.out.print("Codigo da bebida: ");
        int cod = sc.nextInt();

        Bebida b = buscarBebida(cod);

        if (b == null) {
            System.out.println("Bebida nao encontrada!");
            return;
        }

        System.out.print("Quantidade a comprar: ");
        int qtd = sc.nextInt();

        b.compraBebida(qtd);
        System.out.println("Compra realizada!");
    }

    private static void venderBebida() {

        System.out.print("Codigo da bebida: ");
        int cod = Integer.parseInt(sc.nextLine());

        Bebida b = buscarBebida(cod);
        if (b == null) {
            System.out.println("Bebida nao encontrada!");
            return;
        }

        System.out.print("Quantidade a vender: ");
        int qtd = Integer.parseInt(sc.nextLine());

        System.out.print("Codigo do cliente: ");
        int codigoCliente = Integer.parseInt(sc.nextLine());

        Cliente c = null;

        for (Cliente cli : clientes) {
            if (cli.getCodigo() == codigoCliente) {
                c = cli;
                break;
            }
        }

        if (c == null) {
            System.out.println("Cliente nao encontrado!");
            return;
        }

        System.out.print("Venda sera fiado? (1=sim / 0=nao): ");
        boolean fiado = Integer.parseInt(sc.nextLine()) == 1;

        if (fiado && !c.getPodeFiado()) {
            System.out.println("Cliente NÃO tem permissão para comprar fiado!");
            return;
        }

        if (b.vendeBebida(qtd, c)) {
            System.out.println("Venda realizada com sucesso!");
        }
    }


    // SALVAR DADOS -----

    private static void salvarArquivo() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("bodega_dados.txt"))) {

            pw.println(empresa);
            pw.println("\n--- CLIENTES ---");
            clientes.forEach(pw::println);

            pw.println("\n--- BEBIDAS ---");
            bebidas.forEach(pw::println);

            System.out.println("Dados salvos em bodega_dados.txt");

        } catch (Exception e) {
            System.out.println("Erro ao salvar arquivo.");
        }
    }
}
