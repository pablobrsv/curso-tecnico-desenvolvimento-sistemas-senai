public class TesteImposto {

    public static void main(String[] args) {
        PessoaFisica pf = new PessoaFisica("Carlos", 4000.00, "123.456.789-00");
        PessoaJuridica pj = new PessoaJuridica("Padaria Serrana", 20000.00, "12.345.678/0001-90");

        System.out.println(pf);
        System.out.printf("Imposto a pagar: R$ %.2f%n%n", pf.calcularImposto());

        System.out.println(pj);
        System.out.printf("Imposto a pagar: R$ %.2f%n", pj.calcularImposto());
    }
}
