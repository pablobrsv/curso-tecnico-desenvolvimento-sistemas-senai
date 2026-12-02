public class Produto {

    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = 0;
    }

    public Produto(String nome, double preco, int quantidadeInicial) {
        this(nome, preco);
        adicionarEstoque(quantidadeInicial);
    }

    public String getNome() {
        return this.nome;
    }

    public double getPreco() {
        return this.preco;
    }

    public int getQuantidade() {
        return this.quantidade;
    }

    public void setPreco(double preco) {
        if (preco <= 0) {
            System.out.println("Preço inválido.");
            return;
        }
        this.preco = preco;
    }

    public void adicionarEstoque(int qtd) {
        if (qtd <= 0) {
            System.out.println("Quantidade inválida.");
            return;
        }
        this.quantidade += qtd;
    }

    public void adicionarEstoque() {
        adicionarEstoque(1);
    }

    public void removerEstoque(int qtd) {
        if (qtd <= 0) {
            System.out.println("Quantidade inválida.");
            return;
        }
        if (qtd > this.quantidade) {
            System.out.println("Estoque insuficiente.");
            return;
        }
        this.quantidade -= qtd;
    }

    public double calcularValorTotal() {
        return this.preco * this.quantidade;
    }

    public void aplicarDesconto(double percentual) {
        if (percentual <= 0 || percentual > 50) {
            System.out.println("Percentual inválido.");
            return;
        }
        this.preco -= this.preco * (percentual / 100.0);
    }

    public void exibir() {
        System.out.printf("%s %.2f | %d un.%n", this.nome, this.preco, this.quantidade);
    }
}
