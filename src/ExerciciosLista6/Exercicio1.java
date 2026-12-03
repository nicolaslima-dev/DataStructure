package ExerciciosLista6;

/**
 * Complexidade Computacional e Justificativa:
 * - Busca pela chave 5 em uma Árvore Binária de Busca (ABB):
 *   A cada nó examinado durante a busca em uma ABB, o espaço de busca válido [min, max]
 *   é estritamente reduzido: se a chave buscada (5) é menor que a chave do nó atual (x),
 *   desce-se para a subárvore esquerda e todas as chaves subsequentes devem ser < x;
 *   se 5 > x, desce-se para a subárvore direita e todas as chaves subsequentes devem ser > x.
 *   A complexidade de uma busca em uma ABB é O(h), onde h é a altura da árvore
 *   (no caso médio/árvore balanceada O(log N), e no pior caso/árvore degenerada O(N)).
 * - Para verificar programaticamente se uma sequência de tamanho K é válida na busca por 5,
 *   percorre-se o vetor mantendo os limites [min, max] atualizados em O(1) a cada passo,
 *   alcançando complexidade de tempo O(K) (ou O(N)) e complexidade de espaço auxiliar O(1).
 * - Resposta da questão: Alternativa (d) [2, 7, 3, 8, 4, 5].
 *   Justificativa: Na sequência (d), ao examinar 7 (como 5 < 7), a busca desce para a
 *   subárvore esquerda de 7, portanto todas as chaves seguintes deveriam ser estritamente
 *   menores que 7. Porém, após o 3, aparece a chave 8 (8 > 7), violando a propriedade de ABB.
 */
public class Exercicio1 {

    public static boolean sequenciaValidaBusca(int[] sequencia, int alvo) {
        int min = Integer.MIN_VALUE;
        int max = Integer.MAX_VALUE;

        for (int i = 0; i < sequencia.length; i++) {
            int atual = sequencia[i];

            if (atual <= min || atual >= max) {
                return false;
            }

            if (alvo < atual) {
                max = atual;
            } else if (alvo > atual) {
                min = atual;
            } else {
                return i == sequencia.length - 1;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int alvo = 5;
        int[][] sequencias = {
            {10, 9, 8, 7, 6, 5},
            {4, 10, 8, 7, 5},
            {1, 10, 2, 9, 3, 8, 4, 7, 6, 5},
            {2, 7, 3, 8, 4, 5},
            {1, 2, 10, 4, 8, 5}
        };
        char[] letras = {'a', 'b', 'c', 'd', 'e'};

        for (int i = 0; i < sequencias.length; i++) {
            boolean valida = sequenciaValidaBusca(sequencias[i], alvo);
            System.out.println("Alternativa " + letras[i] + ": " + (valida ? "Válida" : "INVÁLIDA (Não pode corresponder)"));
        }
    }
}
