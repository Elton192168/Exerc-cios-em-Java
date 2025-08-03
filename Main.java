import java.util.Scanner;

public class Main {

    public static void main(String[] args) {


        Scanner teclado = new Scanner(System.in);

        // Entrada principal
        System.out.print("Nome do produto: ");
        String nome = teclado.nextLine();

        System.out.print("Preço do produto: ");
        double preco = teclado.nextDouble();

        System.out.print("Quantidade em estoque: ");
        int quantidade = teclado.nextInt();

        // Criando o objeto Produto
        Produto produto = new Produto(nome, quantidade, preco);

        // Mostrando os dados iniciais
        System.out.println("\n--- DADOS DO PRODUTO ---");
        produto.mostrar_dados();

        // Entrada de produtos no estoque
        System.out.print("\nQuantidade a adicionar no estoque: ");
        int entrada = teclado.nextInt();
        produto.adicionar_Estoque(entrada);

        System.out.println("\n--- DADOS ATUALIZADOS ---");
        produto.mostrar_dados();

        // Saída de produtos no estoque
        System.out.print("\nQuantidade a remover do estoque: ");
        int saida = teclado.nextInt();
        produto.removerEstoque(saida);

        System.out.println("\n--- DADOS ATUALIZADOS FINAL ---");
        produto.mostrar_dados();

        teclado.close();
    }
}

