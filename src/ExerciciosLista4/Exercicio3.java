package ExerciciosLista4;

/**
 * Exercício 3:
 * Implemente uma lista ordenada genérica (usando Generics de Java) que armazene nomes
 * em ordem alfabética. Lembre-se de manter a prioridade de ordenação da lista nos métodos
 * implementados. Para cada método, diga a sua complexidade.
 *
 * Complexidade Computacional dos Métodos (seja N o número de elementos na lista):
 * - Construtor Exercicio3(): O(1), apenas inicializa 'prim' como null e 'qtd' como 0.
 * - vazia(): O(1), verifica apenas se 'prim == null'.
 * - tamanho(): O(1), retorna diretamente o atributo 'qtd' mantido atualizado.
 * - insere(T novo): O(N) no pior caso, pois percorre a lista utilizando compareTo()
 *   enquanto o elemento atual for alfabeticamente menor que o novo elemento, para
 *   encontrar a posição exata de inserção e manter a ordenação. No melhor caso (inserção
 *   no início), é O(1).
 * - busca(T elem): O(N) no pior caso, pois percorre a lista enquanto o elemento atual
 *   for menor que o buscado (podendo interromper a busca antecipadamente caso encontre
 *   um elemento maior, graças à ordenação).
 * - remove(T elem): O(N) no pior caso, pois percorre a lista até encontrar o elemento
 *   (ou um elemento maior) e ajusta as referências em O(1).
 * - imprime(): O(N), pois visita todos os N elos da lista para imprimi-los.
 */
public class Exercicio3<T extends Comparable<T>> extends ListaGenerica<T> {
    protected int qtd;

    public Exercicio3() {
        super();
        qtd = 0;
    }

    @Override
    public boolean vazia() {
        return prim == null;
    }

    @Override
    public int tamanho() {
        return qtd;
    }

    @Override
    public void insere(T novo) {
        Elo p, q;
        Elo ant = null;

        q = new Elo(novo);

        for (p = prim; ((p != null) && (p.dado.compareTo(novo) < 0)); p = p.prox) {
            ant = p;
        }

        if (ant == null) {
            prim = q;
        } else {
            ant.prox = q;
        }

        q.prox = p;
        qtd++;
    }

    @Override
    public boolean busca(T elem) {
        Elo p;

        for (p = prim; ((p != null) && (p.dado.compareTo(elem) <= 0)); p = p.prox) {
            if (p.dado.compareTo(elem) == 0) {
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean remove(T elem) {
        Elo p;
        Elo ant = null;

        for (p = prim; ((p != null) && (p.dado.compareTo(elem) < 0)); p = p.prox) {
            ant = p;
        }

        if ((p == null) || (p.dado.compareTo(elem) != 0)) {
            return false;
        }

        if (p == prim) {
            prim = prim.prox;
        } else {
            ant.prox = p.prox;
        }

        p = null;
        qtd--;

        return true;
    }

    @Override
    public void imprime() {
        super.imprime();
    }

    public static void main(String[] args) {
        Exercicio3<String> nomes = new Exercicio3<>();
        nomes.insere("Pedro");
        nomes.insere("Ana");
        nomes.insere("Gabriel");
        nomes.insere("Carlos");
        nomes.insere("Beatriz");

        nomes.imprime();
        System.out.println("Tamanho: " + nomes.tamanho());
        System.out.println("Busca 'Gabriel': " + nomes.busca("Gabriel"));
        System.out.println("Busca 'Lucas': " + nomes.busca("Lucas"));

        nomes.remove("Carlos");
        nomes.imprime();
    }
}

