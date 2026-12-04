public class OrdenacaoNotas {

    public static void exibirVetor(double[] vetor) {
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        double[] notas = {7.5, 9.0, 4.5, 8.0, 6.0};

        // 2. Exibir o vetor antes da ordenação
        System.out.println("Antes:");
        exibirVetor(notas);
        System.out.println();

        // 3 e Desafio: Ordenação crescente com Bubble Sort e contagem de trocas
        int trocasCrescente = 0;
        for (int i = 0; i < notas.length - 1; i++) {
            for (int j = 0; j < notas.length - 1 - i; j++) {
                if (notas[j] > notas[j + 1]) {
                    double aux = notas[j];
                    notas[j] = notas[j + 1];
                    notas[j + 1] = aux;
                    trocasCrescente++;
                }
            }
        }

        // 4. Exibir o vetor em ordem crescente e o total de trocas
        System.out.println("Crescente:");
        exibirVetor(notas);
        System.out.println("Trocas na ordenação crescente: " + trocasCrescente);
        System.out.println();

        // 5. Inverter a comparação (<) para ordenar em ordem decrescente
        for (int i = 0; i < notas.length - 1; i++) {
            for (int j = 0; j < notas.length - 1 - i; j++) {
                if (notas[j] < notas[j + 1]) {
                    double aux = notas[j];
                    notas[j] = notas[j + 1];
                    notas[j + 1] = aux;
                }
            }
        }

        System.out.println("Decrescente:");
        exibirVetor(notas);
    }
}
