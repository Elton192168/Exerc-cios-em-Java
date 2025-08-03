public class Produto {

    // Dados do usuário:
    String nome_prod;
    int quantidade;
    double preco_prod;

    // Construtor
    public Produto(String nome_prod, int quantidade, double preco_prod) {

        this.nome_prod = nome_prod;
        this.preco_prod = preco_prod;
        this.quantidade = quantidade;
    }

    // Calculando o valor total do estoque:
    public double valor_total_estoque() {

        return preco_prod * quantidade;
    }

    public void adicionar_Estoque(int quantidade) {

        this.quantidade += quantidade;

    }

    public void removerEstoque(int quantidade) {

        this.quantidade -= quantidade;
    }

    public void mostrar_dados() {

        System.out.println("Produto: " + nome_prod);
        System.out.println("Preço: " + preco_prod);
        System.out.println("Quantidade em estoque: " + quantidade);
        System.out.println("Valor total em estoque: " + valor_total_estoque());

    }
}
