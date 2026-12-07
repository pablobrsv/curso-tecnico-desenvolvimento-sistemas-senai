public class Exercicio06 {

    public static void main(String[] args) {
        Livro[] livros = {
            new Livro("Dom Casmurro", "Machado de Assis", 35.90),
            new Livro("Java: Como Programar", "Deitel", 289.00),
            new Livro("O Cortiço", "Aluísio Azevedo", 29.90),
            new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 42.50),
            new Livro("Lógica de Programação", "Forbellone", 89.90)
        };

        for (int i = 0; i < livros.length - 1; i++) {
            for (int j = 0; j < livros.length - 1 - i; j++) {
                if (livros[j].getPreco() > livros[j + 1].getPreco()) {
                    Livro aux = livros[j];
                    livros[j] = livros[j + 1];
                    livros[j + 1] = aux;
                }
            }
        }

        for (int i = 0; i < livros.length; i++) {
            System.out.printf("%s | R$ %.2f%n", livros[i].getTitulo(), livros[i].getPreco());
        }
    }
}
