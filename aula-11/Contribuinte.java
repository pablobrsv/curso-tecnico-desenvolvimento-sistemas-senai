public class Contribuinte {

    private String nome;
    protected double rendimentos;

    public Contribuinte(String nome, double rendimentos) {
        this.nome = nome;
        this.rendimentos = rendimentos;
    }

    public String getNome() {
        return this.nome;
    }

    public double getRendimentos() {
        return this.rendimentos;
    }

    public double calcularImposto() {
        return 0.0;
    }

    @Override
    public String toString() {
        return String.format("Nome: %s | Rendimentos: R$ %.2f", this.nome, this.rendimentos);
    }
}
