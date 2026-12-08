public class PessoaJuridica extends Contribuinte {

    private String cnpj;

    public PessoaJuridica(String nome, double rendimentos, String cnpj) {
        super(nome, rendimentos);
        this.cnpj = cnpj;
    }

    public String getCnpj() {
        return this.cnpj;
    }

    @Override
    public double calcularImposto() {
        return this.rendimentos * 0.15;
    }

    @Override
    public String toString() {
        return super.toString() + " | CNPJ: " + this.cnpj;
    }
}
