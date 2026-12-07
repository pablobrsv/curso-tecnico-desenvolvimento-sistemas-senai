public class Exercicio03 {

    public static void main(String[] args) {
        Livro[] livros = {
            new Livro("Dom Casmurro", "Machado de Assis", 35.90),
            new Livro("Java: Como Programar", "Deitel", 289.00),
            new Livro("O Cortiço", "Aluísio Azevedo", 29.90),
            new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 42.50),
            new Livro("Lógica de Programação", "Forbellone", 89.90)
        };

        double total = 0.0;
        for (int i = 0; i < livros.length; i++) {
            total += livros[i].getPreco();
        }

        double precoMedio = total / livros.length;

        System.out.printf("Total: R$ %.2f%n", total);
        System.out.printf("Preço médio: R$ %.2f%n", precoMedio);
    }
}
