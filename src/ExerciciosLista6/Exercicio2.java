package ExerciciosLista6;

/**
 * Complexidade Computacional e Justificativa:
 * - Tanto o caminhamento em ordem (mostraEmOrdem) quanto o caminhamento em pós-ordem
 *   (mostraPosOrdem) visitam cada um dos N nós da árvore exatamente uma única vez,
 *   executando apenas operações de impressão de custo constante O(1) por nó.
 * - Portanto, a complexidade de tempo alcançada para ambos os métodos é O(N), onde N é
 *   o número total de nós da árvore.
 * - A complexidade de espaço auxiliar deve-se à pilha de chamadas recursivas, sendo O(h),
 *   onde h é a altura da árvore (O(log N) para árvore balanceada e O(N) no pior caso
 *   de árvore degenerada).
 */
public class Exercicio2<Chave extends Comparable<Chave>, Valor> extends ArvBinBusca<Chave, Valor> {

    public void mostraEmOrdem() {
        mostraEmOrdem(raiz);
        System.out.println();
    }

    private void mostraEmOrdem(No x) {
        if (x == null)
            return;

        System.out.print("[");
        mostraEmOrdem(x.esq);
        System.out.print("<" + x.chave + ">");
        mostraEmOrdem(x.dir);
        System.out.print("]");
    }

    public void mostraPosOrdem() {
        mostraPosOrdem(raiz);
        System.out.println();
    }

    private void mostraPosOrdem(No x) {
        if (x == null)
            return;

        System.out.print("[");
        mostraPosOrdem(x.esq);
        mostraPosOrdem(x.dir);
        System.out.print("<" + x.chave + ">");
        System.out.print("]");
    }

    public void mostraPreOrdem() {
        mostraPreOrdem(raiz);
        System.out.println();
    }

    private void mostraPreOrdem(No x) {
        if (x == null)
            return;

        System.out.print("[");
        System.out.print("<" + x.chave + ">");
        mostraPreOrdem(x.esq);
        mostraPreOrdem(x.dir);
        System.out.print("]");
    }

    public static void main(String[] args) {
        Exercicio2<Integer, String> arv = new Exercicio2<>();
        arv.put(10, "A");
        arv.put(5, "B");
        arv.put(20, "C");
        arv.put(2, "D");
        arv.put(7, "E");

        System.out.print("Pré-ordem: ");
        arv.mostraPreOrdem();

        System.out.print("Em ordem:  ");
        arv.mostraEmOrdem();

        System.out.print("Pós-ordem: ");
        arv.mostraPosOrdem();
    }
}
