package ExerciciosLista6;

/**
 * Complexidade Computacional e Justificativa:
 * - Em vez de recalcular a altura das subárvores a partir do zero em cada nó (o que
 *   levaria a uma complexidade O(N^2) no pior caso ou O(N log N) em árvores balanceadas),
 *   o método auxiliar verificaAlturaBalanceada(No x) realiza um único percurso em
 *   pós-ordem (bottom-up), calculando a altura e verificando o balanceamento
 *   simultaneamente.
 * - Para cada nó visitado, obtém-se o retorno das subárvores esquerda e direita:
 *   se qualquer subárvore já estiver desbalanceada (indicado pelo valor sentinela -2)
 *   ou se a diferença absoluta entre as alturas das subárvores esquerda e direita for
 *   maior que 1 (|altEsq - altDir| > 1), propaga-se imediatamente o valor -2; caso
 *   contrário, retorna-se a altura real do nó (1 + max(altEsq, altDir)) em tempo O(1).
 * - Como cada um dos N nós da árvore é visitado no máximo uma única vez com custo
 *   constante O(1) por nó, a complexidade de tempo alcançada é O(N) (linear e ótima).
 * - A complexidade de espaço auxiliar é O(h) na pilha de recursão, onde h é a altura
 *   da árvore (O(log N) se a árvore for balanceada e O(N) no pior caso).
 */
public class Exercicio7<Chave extends Comparable<Chave>, Valor> extends ArvBinBusca<Chave, Valor> {

    private static final int DESBALANCEADA = -2;

    public boolean eBalanceada() {
        return verificaAlturaBalanceada(raiz) != DESBALANCEADA;
    }

    private int verificaAlturaBalanceada(No x) {
        if (x == null)
            return -1;

        int altEsq = verificaAlturaBalanceada(x.esq);
        if (altEsq == DESBALANCEADA)
            return DESBALANCEADA;

        int altDir = verificaAlturaBalanceada(x.dir);
        if (altDir == DESBALANCEADA)
            return DESBALANCEADA;

        if (Math.abs(altEsq - altDir) > 1)
            return DESBALANCEADA;

        return 1 + Math.max(altEsq, altDir);
    }

    public static void main(String[] args) {
        Exercicio7<Integer, String> arvBalanceada = new Exercicio7<>();
        int[] chavesBal = {10, 5, 15, 3, 7, 12, 20};
        for (int c : chavesBal) {
            arvBalanceada.put(c, "V" + c);
        }

        Exercicio7<Integer, String> arvDesbalanceada = new Exercicio7<>();
        int[] chavesDesbal = {10, 5, 15, 12, 20, 11, 13};
        for (int c : chavesDesbal) {
            arvDesbalanceada.put(c, "V" + c);
        }

        System.out.println("Árvore 1 é balanceada? " + arvBalanceada.eBalanceada());
        System.out.println("Árvore 2 é balanceada? " + arvDesbalanceada.eBalanceada());
    }
}
