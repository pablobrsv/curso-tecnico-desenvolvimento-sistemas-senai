public class Exercicio07 {

    public static int buscarPorConta(ContaBancaria[] contas, int numero) {
        for (int i = 0; i < contas.length; i++) {
            if (contas[i].getConta() == numero) {
                return i;
            }
        }
        return -1;
    }

    public static void depositarPorNumero(ContaBancaria[] contas, int numero, double valor) {

        int posicao = buscarPorConta(contas, numero);
        if (posicao == -1) {
            System.out.println("Conta " + numero + " não encontrada.");
            return;
        }
        System.out.println("Conta " + numero + " encontrada na posição " + posicao + ".");
        contas[posicao].depositar(valor);
        System.out.println(contas[posicao].getTitular() + " | " + contas[posicao].getSaldo());
    }

    public static void main(String[] args) {

        ContaBancaria[] contas = {
            new ContaBancaria("José Almeida", 101, 10011, 500.0),
            new ContaBancaria("Francisca Lima", 201, 10022, 1200.0),
            new ContaBancaria("Raimundo Costa", 102, 20011, 300.0),
            new ContaBancaria("Valéria Nunes", 301, 30011, 150.0)
        };

        depositarPorNumero(contas, 20011, 250.0);
        depositarPorNumero(contas, 55555, 100.0);
    }
}
