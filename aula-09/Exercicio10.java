public class Exercicio10 {

    public static void main(String[] args) {
        Aluno[] alunos = {
            new Aluno("Luiz", 8.0, 9.0),
            new Aluno("Patrícia", 5.0, 6.0),
            new Aluno("Severino", 7.0, 7.5),
            new Aluno("Jackson", 9.5, 8.5)
        };

        for (int i = 0; i < alunos.length - 1; i++) {
            for (int j = 0; j < alunos.length - 1 - i; j++) {
                if (alunos[j].calcularMedia() < alunos[j + 1].calcularMedia()) {
                    Aluno aux = alunos[j];
                    alunos[j] = alunos[j + 1];
                    alunos[j + 1] = aux;
                }
            }
        }

        System.out.println("Ranking:");
        for (int i = 0; i < alunos.length; i++) {
            System.out.println((i + 1) + "º " + alunos[i].getNome() + " | " + alunos[i].calcularMedia());
        }
    }
}
