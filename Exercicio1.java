public class Exercicio01 {

    public static void main(String[] args) {
        Aluno[] alunos = {
            new Aluno("Luiz", 8.0, 9.0),
            new Aluno("Patrícia", 5.0, 6.0),
            new Aluno("Severino", 7.0, 7.5),
            new Aluno("Jackson", 9.5, 8.5)
        };

        for (int i = 0; i < alunos.length; i++) {
            System.out.println(alunos[i].getNome() + " | média: " + alunos[i].calcularMedia());
        }
    }
}
