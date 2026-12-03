package ExerciciosLista6;

/**
 * Complexidade Computacional e Justificativa:
 * - Sejam N e M o número de nós da árvore corrente e da árvore passada por parâmetro,
 *   respectivamente.
 * - O método percorre simultaneamente os nós correspondentes de ambas as árvores em
 *   tempo constante O(1) por par de nós visitados, interrompendo imediatamente a
 *   recursão caso um nó seja nulo e o outro não.
 * - Assim, no pior caso (quando as árvores são similares ou diferem apenas nas últimas
 *   folhas), são visitados min(N, M) nós. Portanto, a complexidade de tempo é O(min(N, M)),
 *   o que equivale a O(N) quando ambas possuem N nós.
 * - A complexidade de espaço auxiliar na pilha de recursão é O(min(h1, h2)), onde h1 e h2
 *   são as alturas das duas árvores (O(log N) em árvores balanceadas e O(N) no pior caso).
 */
public class Exercicio4<Chave extends Comparable<Chave>, Valor> extends ArvBinBusca<Chave, Valor> {

    public boolean eSimilar(ArvBinBusca<Chave, Valor> arvore) {
        if (arvore == null)
            return false;

        return eSimilar(this.raiz, arvore.raiz);
    }

    private boolean eSimilar(No no1, No no2) {
        if (no1 == null && no2 == null)
            return true;

        if (no1 == null || no2 == null)
            return false;

        return eSimilar(no1.esq, no2.esq) && eSimilar(no1.dir, no2.dir);
    }

    public static void main(String[] args) {
        Exercicio4<Integer, String> arv1 = new Exercicio4<>();
        arv1.put(10, "A");
        arv1.put(5, "B");
        arv1.put(15, "C");

        Exercicio4<Integer, String> arv2 = new Exercicio4<>();
        arv2.put(20, "X");
        arv2.put(10, "Y");
        arv2.put(30, "Z");

        Exercicio4<Integer, String> arv3 = new Exercicio4<>();
        arv3.put(10, "A");
        arv3.put(5, "B");

        System.out.println("arv1 e arv2 similares: " + arv1.eSimilar(arv2));
        System.out.println("arv1 e arv3 similares: " + arv1.eSimilar(arv3));
    }
}
