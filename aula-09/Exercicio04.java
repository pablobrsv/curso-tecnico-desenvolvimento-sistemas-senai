public class Exercicio04 {

    public static void main(String[] args) {
        Funcionario[] funcionarios = {
            new Funcionario("Ricardo", 2500.00),
            new Funcionario("Tereza", 3200.00),
            new Funcionario("Josué", 4100.00),
            new Funcionario("Marlene", 1800.00)
        };

        funcionarios[0].aumentarSalario(40);

        for (int i = 0; i < funcionarios.length; i++) {
            double salarioAntes = funcionarios[i].getSalario();
            funcionarios[i].aumentarSalario(10);
            System.out.printf(
                "%s | R$ %.2f -> R$ %.2f%n",
                funcionarios[i].getNome(),
                salarioAntes,
                funcionarios[i].getSalario()
            );
        }
    }
}
