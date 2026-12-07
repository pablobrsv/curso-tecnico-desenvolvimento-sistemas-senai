public class Exercicio08 {

    public static void exibirFaixaSalarial(Funcionario[] funcionarios, double minimo, double maximo) {
        System.out.printf("Faixa de R$ %.2f a R$ %.2f:%n", minimo, maximo);
        int encontrados = 0;

        for (int i = 0; i < funcionarios.length; i++) {
            double salarioAtual = funcionarios[i].getSalario();
            if (salarioAtual >= minimo && salarioAtual <= maximo) {
                System.out.printf("%s | R$ %.2f%n", funcionarios[i].getNome(), salarioAtual);
                encontrados++;
            }
        }

        if (encontrados == 0) {
            System.out.println("Nenhum funcionário nessa faixa.");
        } else {
            System.out.println("Encontrados: " + encontrados);
        }
    }

    public static void main(String[] args) {
        Funcionario[] funcionarios = {
            new Funcionario("Ricardo", 2500.00),
            new Funcionario("Tereza", 3200.00),
            new Funcionario("Josué", 4100.00),
            new Funcionario("Marlene", 1800.00)
        };

        exibirFaixaSalarial(funcionarios, 2000.00, 3500.00);
        exibirFaixaSalarial(funcionarios, 5000.00, 8000.00);
    }
}
