package ExerciciosLista5;

/**
 * Exercício 3:
 * Implemente um método que inverta a ordem de uma lista circular e retorne a lista invertida.
 * Protótipo: public ListaCircular inverteLista();
 *
 * Complexidade Computacional:
 * Seja N o número de elementos na lista circular.
 * Primeiro, realiza-se um percurso até o último elemento da lista para encontrar o
 * antecessor de `prim`, o que leva O(N) operações.
 * Em seguida, percorre-se a lista mais uma vez com um laço `do-while` de N iterações,
 * invertendo os ponteiros `prox` de cada elo em tempo O(1) por elemento.
 * Assim, a complexidade de tempo total é O(N) + O(N) = O(N) (linear), e a complexidade
 * de espaço auxiliar é O(1), pois a inversão dos ponteiros é feita in-place.
 */
public class Exercicio3 extends ListaCircular {

    public ListaCircular inverteLista() {
        if (this.vazia() || prim.prox == prim) {
            return this;
        }

        Elo p, q, ant;

        for (p = prim; p.prox != prim; p = p.prox)
            ;

        ant = p;
        p = prim;

        do {
            q = p.prox;
            p.prox = ant;
            ant = p;
            p = q;
        } while (p != prim);

        prim = ant;

        return this;
    }

    public static void main(String[] args) {
        Exercicio3 lista = new Exercicio3();
        lista.insere(10);
        lista.insere(20);
        lista.insere(30);
        lista.insere(40);

        System.out.print("Original - ");
        lista.imprime();

        lista.inverteLista();

        System.out.print("Invertida - ");
        lista.imprime();
    }
}

