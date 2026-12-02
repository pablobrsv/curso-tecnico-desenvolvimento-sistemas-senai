public class MainProduto {

    public static int buscarPorNome(Produto[] produtos, String nomeBuscado) {
        for (int i = 0; i < produtos.length; i++) {
            if (produtos[i].getNome().equalsIgnoreCase(nomeBuscado)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Produto[] produtos = {
            new Produto("Caneta", 2.50, 40),
            new Produto("Caderno", 18.90, 7),
            new Produto("Borracha", 1.20, 15),
            new Produto("Lápis", 1.50, 30)
        };

        double totalEstoque = 0.0;
        Produto menorEstoque = produtos[0];
        Produto maiorValorEstoque = produtos[0];

        for (int i = 0; i < produtos.length; i++) {
            produtos[i].exibir();

            totalEstoque += produtos[i].calcularValorTotal();

            if (produtos[i].getQuantidade() < menorEstoque.getQuantidade()) {
                menorEstoque = produtos[i];
            }

            if (produtos[i].calcularValorTotal() > maiorValorEstoque.calcularValorTotal()) {
                maiorValorEstoque = produtos[i];
            }
        }

        System.out.println();
        System.out.printf("Total: R$ %.2f%n", totalEstoque);
        System.out.println("Menor estoque: " + menorEstoque.getNome());
        System.out.printf(
            "Maior valor em estoque: %s (R$ %.2f)%n",
            maiorValorEstoque.getNome(),
            maiorValorEstoque.calcularValorTotal()
        );

        int posBorracha = buscarPorNome(produtos, "Borracha");
        int posRegua = buscarPorNome(produtos, "Régua");

        String textoBorracha = (posBorracha != -1) ? String.valueOf(posBorracha) : "Não foi encontrado";
        String textoRegua = (posRegua != -1) ? String.valueOf(posRegua) : "Não foi encontrado";

        System.out.println("Borracha: " + textoBorracha + " | Régua: " + textoRegua);
    }
}
