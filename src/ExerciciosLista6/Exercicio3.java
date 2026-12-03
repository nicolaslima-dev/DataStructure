package ExerciciosLista6;

/**
 * Complexidade Computacional e Justificativa:
 * - Seja N o número de elementos contidos no vetor passado como parâmetro.
 * - O método percorre os N elementos do vetor e, para cada elemento, realiza uma
 *   inserção (put) na árvore binária de busca.
 * - Cada chamada a put() percorre um caminho da raiz até uma folha, cujo custo é
 *   proporcional à altura atual h da árvore, isto é, O(h).
 * - No caso médio (chaves em ordem aleatória, gerando árvore aproximadamente balanceada
 *   com h = O(log N)), a complexidade de tempo total é O(N log N) e o espaço na pilha
 *   de recursão é O(log N).
 * - No pior caso (vetor já ordenado crescente ou decrescentemente, gerando uma árvore
 *   degenerada com h = O(N)), a i-ésima inserção custa O(i), resultando em complexidade
 *   de tempo O(N^2) e espaço de pilha O(N).
 * - A complexidade de espaço total para armazenar a árvore construída é O(N).
 */
public class Exercicio3 extends ArvBinBusca<Integer, Integer> {

    public void constroiArvore(int[] vetor) {
        raiz = null;
        if (vetor == null)
            return;

        for (int i = 0; i < vetor.length; i++) {
            put(vetor[i], vetor[i]);
        }
    }

    public static void main(String[] args) {
        Exercicio3 arv = new Exercicio3();
        int[] vetor = {10, 5, 20, 2, 7, 15, 25};

        arv.constroiArvore(vetor);
        System.out.print("Árvore construída: ");
        arv.mostra();
        System.out.println();
    }
}
