package ExerciciosLista6;

/**
 * Complexidade Computacional e Justificativa:
 * - O método utiliza a propriedade de ordenação da Árvore Binária de Busca para podar
 *   subárvores inteiras que estão fora do intervalo [chaveMin, chaveMax] sem precisar
 *   chamar o método delete() repetidamente:
 *   1. Se x.chave < chaveMin, toda a subárvore esquerda de x também possui chaves
 *      estritamente menores que chaveMin; logo, toda a subárvore esquerda e o próprio
 *      nó x são descartados em O(1), retornando apenas o resultado ajustado de x.dir.
 *   2. Se x.chave > chaveMax, toda a subárvore direita de x também possui chaves
 *      estritamente maiores que chaveMax; logo, toda a subárvore direita e o próprio
 *      nó x são descartados em O(1), retornando apenas o resultado ajustado de x.esq.
 *   3. Se chaveMin <= x.chave <= chaveMax, o nó x permanece e suas subárvores esquerda
 *      e direita são ajustadas recursivamente.
 * - Com essa poda baseada na propriedade da ABB, o algoritmo percorre apenas os nós que
 *   permanecem no intervalo [chaveMin, chaveMax] e os nós nos caminhos de fronteira
 *   (de custo O(h)). Portanto, a complexidade de tempo é O(h + K), onde h é a altura da
 *   árvore e K é a quantidade de nós dentro do intervalo, sendo O(N) no pior caso em que
 *   quase todos os N nós são visitados.
 * - A complexidade de espaço auxiliar é O(h) devido à pilha de chamadas recursivas.
 */
public class Exercicio5<Chave extends Comparable<Chave>, Valor> extends ArvBinBusca<Chave, Valor> {

    public boolean removeForaIntervalo(Chave chaveMin, Chave chaveMax) {
        if (chaveMin == null || chaveMax == null)
            throw new IllegalArgumentException("As chaves de limite não podem ser null!");

        if (chaveMin.compareTo(chaveMax) > 0) {
            boolean removeu = (raiz != null);
            raiz = null;
            return removeu;
        }

        boolean[] removeu = new boolean[]{false};
        raiz = removeForaIntervalo(raiz, chaveMin, chaveMax, removeu);
        return removeu[0];
    }

    private No removeForaIntervalo(No x, Chave chaveMin, Chave chaveMax, boolean[] removeu) {
        if (x == null)
            return null;

        int cmpMin = x.chave.compareTo(chaveMin);
        if (cmpMin < 0) {
            removeu[0] = true;
            return removeForaIntervalo(x.dir, chaveMin, chaveMax, removeu);
        }

        int cmpMax = x.chave.compareTo(chaveMax);
        if (cmpMax > 0) {
            removeu[0] = true;
            return removeForaIntervalo(x.esq, chaveMin, chaveMax, removeu);
        }

        x.esq = removeForaIntervalo(x.esq, chaveMin, chaveMax, removeu);
        x.dir = removeForaIntervalo(x.dir, chaveMin, chaveMax, removeu);
        return x;
    }

    public static void main(String[] args) {
        Exercicio5<Integer, String> arv = new Exercicio5<>();
        int[] chaves = {15, 10, 20, 8, 12, 16, 25};
        for (int c : chaves) {
            arv.put(c, "V" + c);
        }

        System.out.print("Original: ");
        arv.mostra();
        System.out.println();

        boolean rem1 = arv.removeForaIntervalo(10, 20);
        System.out.println("Removeu fora de [10, 20]? " + rem1);
        System.out.print("Após remoção: ");
        arv.mostra();
        System.out.println();

        boolean rem2 = arv.removeForaIntervalo(10, 20);
        System.out.println("Removeu novamente fora de [10, 20]? " + rem2);
    }
}
