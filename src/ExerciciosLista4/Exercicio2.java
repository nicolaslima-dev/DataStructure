package ExerciciosLista4;

/**
 * Exercício 2:
 * Elabore um algoritmo que, dadas duas listas encadeadas ordenadas, intercale as duas
 * listas de maneira ordenada, resultando em uma lista resultante também ordenada.
 *
 * Complexidade Computacional:
 * Seja N o número de elementos da primeira lista ordenada (l1) e M o número de elementos
 * da segunda lista ordenada (l2).
 * O algoritmo percorre simultaneamente as duas listas com os ponteiros 'p1' e 'p2' e
 * mantém um ponteiro 'ult' para o último elo da lista resultante (l3). A cada iteração,
 * compara os elementos apontados por 'p1' e 'p2' e anexa o menor diretamente no final
 * de l3 em tempo constante O(1) usando 'ult'. Quando uma das listas termina, os elementos
 * restantes da outra lista são copiados sequencialmente, também em O(1) por elemento.
 * Assim, são realizadas exatamente N + M iterações de custo O(1).
 * Portanto, a complexidade de tempo alcançada é O(N + M) e a de espaço é O(N + M).
 */
public class Exercicio2 extends ListaOrdenada {

    public static ListaOrdenada intercala(ListaOrdenada l1, ListaOrdenada l2) {
        ListaOrdenada l3 = new ListaOrdenada();
        Elo p1 = (l1 != null) ? l1.prim : null;
        Elo p2 = (l2 != null) ? l2.prim : null;
        Elo ult = null;

        while (p1 != null && p2 != null) {
            int menor;
            if (p1.dado <= p2.dado) {
                menor = p1.dado;
                p1 = p1.prox;
            } else {
                menor = p2.dado;
                p2 = p2.prox;
            }

            Elo novo = l3.new Elo(menor);
            if (l3.prim == null) {
                l3.prim = novo;
                ult = novo;
            } else {
                ult.prox = novo;
                ult = novo;
            }
        }

        while (p1 != null) {
            Elo novo = l3.new Elo(p1.dado);
            if (l3.prim == null) {
                l3.prim = novo;
                ult = novo;
            } else {
                ult.prox = novo;
                ult = novo;
            }
            p1 = p1.prox;
        }

        while (p2 != null) {
            Elo novo = l3.new Elo(p2.dado);
            if (l3.prim == null) {
                l3.prim = novo;
                ult = novo;
            } else {
                ult.prox = novo;
                ult = novo;
            }
            p2 = p2.prox;
        }

        return l3;
    }

    public static void main(String[] args) {
        ListaOrdenada l1 = new ListaOrdenada();
        l1.insere(7);
        l1.insere(3);
        l1.insere(1);
        l1.insere(9);

        ListaOrdenada l2 = new ListaOrdenada();
        l2.insere(8);
        l2.insere(2);
        l2.insere(6);
        l2.insere(4);

        System.out.print("Lista 1 - ");
        l1.imprime();
        System.out.print("Lista 2 - ");
        l2.imprime();

        ListaOrdenada l3 = intercala(l1, l2);
        System.out.print("Intercalada (Lista 3) - ");
        l3.imprime();
    }
}

