public class Exercicio09 {

    public static void main(String[] args) {
        Produto[] produtos = {
            new Produto("Caneta", 2.50, 40),
            new Produto("Caderno", 18.90, 7),
            new Produto("Borracha", 1.20, 15),
            new Produto("Lápis", 1.50, 30)
        };

        for (int i = 0; i < produtos.length - 1; i++) {
            for (int j = 0; j < produtos.length - 1 - i; j++) {
                if (produtos[j].getQuantidade() < produtos[j + 1].getQuantidade()) {
                    Produto aux = produtos[j];
                    produtos[j] = produtos[j + 1];
                    produtos[j + 1] = aux;
                }
            }
        }

        System.out.println("Produtos do maior para o menor estoque:");
        for (int i = 0; i < produtos.length; i++) {
            produtos[i].exibir();
        }
    }
}
