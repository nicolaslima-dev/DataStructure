package ExerciciosLista5;

/**
 * Exercício 5:
 * Para a classe ListaDuplamente, crie um método que use recursão para verificar se a
 * lista corrente, isto é, para a qual o método é chamado, é igual a uma lista lista2
 * passada como parâmetro. Note que você pode criar um ou mais métodos auxiliares.
 * Protótipo: public boolean verificaIgualdade(ListaDuplamente lista2);
 *
 * Complexidade Computacional:
 * Seja N o tamanho da lista corrente e M o tamanho de lista2.
 * O método auxiliar recursivo avança simultaneamente um elo em cada lista por chamada,
 * realizando uma comparação de custo O(1) em cada passo.
 * A recursão para assim que encontra elos diferentes ou quando uma das listas chega ao fim.
 * No pior caso (listas iguais de tamanho N = M), são feitas N + 1 chamadas recursivas.
 * Portanto, a complexidade de tempo é O(min(N, M)) — ou O(N) para listas de mesmo tamanho —
 * e a complexidade de espaço na pilha de chamadas recursivas também é O(min(N, M)).
 */
public class Exercicio5 extends ListaDuplamente {

    public boolean verificaIgualdade(ListaDuplamente lista2) {
        if (lista2 == null) {
            return false;
        }
        return verificaIgualdadeRecursivo(this.prim, lista2.prim);
    }

    private boolean verificaIgualdadeRecursivo(Elo p1, Elo p2) {
        if (p1 == null && p2 == null) {
            return true;
        }

        if (p1 == null || p2 == null) {
            return false;
        }

        if (p1.dado != p2.dado) {
            return false;
        }

        return verificaIgualdadeRecursivo(p1.prox, p2.prox);
    }

    public static void main(String[] args) {
        Exercicio5 l1 = new Exercicio5();
        l1.insere(30);
        l1.insere(20);
        l1.insere(10);

        ListaDuplamente l2 = new ListaDuplamente();
        l2.insere(30);
        l2.insere(20);
        l2.insere(10);

        ListaDuplamente l3 = new ListaDuplamente();
        l3.insere(99);
        l3.insere(20);
        l3.insere(10);

        System.out.println("L1 é igual a L2? " + l1.verificaIgualdade(l2)); // true
        System.out.println("L1 é igual a L3? " + l1.verificaIgualdade(l3)); // false
    }
}

