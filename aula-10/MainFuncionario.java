public class MainFuncionario {

    public static void main(String[] args) {
        Gerente gerente = new Gerente("Carlos Silva", "111.222.333-44", 6500.00, "TI");
        Assistente assistente = new Assistente("Ana Souza", "555.666.777-88", 2800.00, 450.00);

        gerente.exibirDados();
        System.out.println("Setor: " + gerente.getSetor());
        System.out.println();

        assistente.exibirDados();
        System.out.printf("Adicional: R$ %.2f%n", assistente.getAdicional());
    }
}
