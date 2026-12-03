package ExerciciosLista5;

/**
 * Exercício 1:
 * Dadas duas listas duplamente encadeadas L1 e L2, sem elementos repetidos,
 * implemente um método estático que realize a interseção das duas listas,
 * criando uma terceira lista L3 contendo a interseção entre as duas listas.
 *
 * Complexidade Computacional:
 * Seja N o número de elementos da lista L1 e M o número de elementos da lista L2.
 * O laço externo percorre todos os N elementos de L1. Para cada elemento de L1,
 * o laço interno percorre até M elementos de L2 para verificar se o elemento
 * pertence a ambas as listas. Caso pertença, a inserção na lista L3 (no início)
 * tem custo constante O(1).
 * Portanto, a complexidade de tempo no pior caso é O(N * M), e a complexidade
 * de espaço adicional é O(min(N, M)) para armazenar os elementos da lista L3.
 */
public class Exercicio1 {

    public static ListaDuplamente intersecao(ListaDuplamente l1, ListaDuplamente l2) {
        ListaDuplamente l3 = new ListaDuplamente();

        if (l1 == null || l2 == null || l1.vazia() || l2.vazia()) {
            return l3;
        }

        for (ListaDuplamente.Elo p1 = l1.prim; p1 != null; p1 = p1.prox) {
            boolean encontrado = false;

            for (ListaDuplamente.Elo p2 = l2.prim; p2 != null; p2 = p2.prox) {
                if (p1.dado == p2.dado) {
                    encontrado = true;
                    break;
                }
            }

            if (encontrado) {
                l3.insere(p1.dado);
            }
        }
        return l3;
    }

    public static void main(String[] args) {
        ListaDuplamente l1 = new ListaDuplamente();
        l1.insere(40);
        l1.insere(30);
        l1.insere(20);
        l1.insere(10);

        ListaDuplamente l2 = new ListaDuplamente();
        l2.insere(50);
        l2.insere(30);
        l2.insere(10);
        l2.insere(5);

        System.out.print("L1 - ");
        l1.imprime();
        System.out.print("L2 - ");
        l2.imprime();

        ListaDuplamente l3 = intersecao(l1, l2);
        System.out.print("Interseção (L3) - ");
        l3.imprime();
    }
}

