package ExerciciosLista6;

/**
 * Complexidade Computacional e Justificativa:
 * - Aproveitando a propriedade de ordenação da Árvore Binária de Busca (ABB), partimos
 *   da raiz e comparamos a chave do nó atual com as chaves de primeiroNo e segundoNo:
 *   1. Se ambas as chaves forem estritamente menores que a chave do nó atual, o menor
 *      ancestral comum está obrigatoriamente na subárvore esquerda (atual = atual.esq).
 *   2. Se ambas as chaves forem estritamente maiores que a chave do nó atual, o menor
 *      ancestral comum está obrigatoriamente na subárvore direita (atual = atual.dir).
 *   3. No primeiro nó em que as chaves divergem de lado (ou em que uma delas é igual ao
 *      próprio nó atual), encontramos o ponto de bifurcação, que é o menor ancestral comum.
 * - Como a cada iteração descemos um nível na árvore, percorremos no máximo um único
 *   caminho da raiz até uma folha. Portanto, a complexidade de tempo alcançada é O(h),
 *   onde h é a altura da árvore (O(log N) em uma árvore balanceada e O(N) no pior caso
 *   de uma árvore degenerada).
 * - Como a busca pelo ancestral comum e a confirmação da presença dos dois nós são feitas
 *   de forma iterativa, a complexidade de espaço auxiliar é O(1) (tempo constante).
 */
public class Exercicio6<Chave extends Comparable<Chave>, Valor> extends ArvBinBusca<Chave, Valor> {

    public No obtemAncestralComum(No primeiroNo, No segundoNo) {
        if (raiz == null || primeiroNo == null || segundoNo == null)
            return null;

        if (primeiroNo.chave == null || segundoNo.chave == null)
            return null;

        No atual = raiz;
        No lca = null;

        while (atual != null) {
            int cmp1 = primeiroNo.chave.compareTo(atual.chave);
            int cmp2 = segundoNo.chave.compareTo(atual.chave);

            if (cmp1 < 0 && cmp2 < 0) {
                atual = atual.esq;
            } else if (cmp1 > 0 && cmp2 > 0) {
                atual = atual.dir;
            } else {
                lca = atual;
                break;
            }
        }

        if (lca == null)
            return null;

        if (!contemNoSubarvore(lca, primeiroNo) || !contemNoSubarvore(lca, segundoNo))
            return null;

        return lca;
    }

    private boolean contemNoSubarvore(No origem, No alvo) {
        No atual = origem;
        while (atual != null) {
            int cmp = alvo.chave.compareTo(atual.chave);
            if (cmp < 0) {
                atual = atual.esq;
            } else if (cmp > 0) {
                atual = atual.dir;
            } else {
                return atual == alvo || atual.chave.compareTo(alvo.chave) == 0;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Exercicio6<Integer, String> arv = new Exercicio6<>();
        int[] chaves = {20, 8, 22, 4, 12, 10, 14};
        for (int c : chaves) {
            arv.put(c, "V" + c);
        }

        ArvBinBusca<Integer, String>.No no10 = arv.getNo(10);
        ArvBinBusca<Integer, String>.No no14 = arv.getNo(14);
        ArvBinBusca<Integer, String>.No no4 = arv.getNo(4);

        System.out.println("Ancestral comum entre 10 e 14: " + arv.obtemAncestralComum(no10, no14).getChave());
        System.out.println("Ancestral comum entre 14 e 8:  " + arv.obtemAncestralComum(no14, arv.getNo(8)).getChave());
        System.out.println("Ancestral comum entre 10 e 22: " + arv.obtemAncestralComum(no10, arv.getNo(22)).getChave());
        System.out.println("Ancestral comum entre 4 e 14:  " + arv.obtemAncestralComum(no4, no14).getChave());
    }
}
