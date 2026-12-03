package ExerciciosLista5;

/**
 * Exercício 2:
 * Para a classe ListaCircular, crie um método para concatenar alternadamente
 * elementos da lista corrente, para a qual o método é chamado, com a lista lista2
 * recebida como parâmetro. O resultado da operação deve ser colocado em uma
 * terceira lista que será retornada.
 * Protótipo: public ListaCircular merge(ListaCircular lista2);
 *
 * Complexidade Computacional:
 * Seja N o tamanho da lista corrente (this) e M o tamanho de lista2.
 * Mantendo um ponteiro para o último elemento inserido na nova lista (ult), cada
 * inserção no final da lista circular resultante é feita em tempo constante O(1).
 * O laço percorre simultaneamente os elementos das duas listas até que ambas
 * cheguem ao fim, realizando exatamente N + M iterações de custo O(1).
 * Portanto, a complexidade de tempo alcançada é O(N + M) e a de espaço é O(N + M).
 * (Obs.: caso fosse utilizado o método insere() padrão a cada passo, que percorre
 * a lista até o fim, a complexidade seria O((N + M)²)).
 */
public class Exercicio2 extends ListaCircular {

    public ListaCircular merge(ListaCircular lista2) {
        Exercicio2 l3 = new Exercicio2();

        Elo p1 = this.prim;
        Elo p2 = (lista2 != null) ? lista2.prim : null;

        boolean p1Terminou = (p1 == null);
        boolean p2Terminou = (p2 == null);

        Elo ult = null;

        while (!p1Terminou || !p2Terminou) {
            if (!p1Terminou) {
                Elo novo = new Elo(p1.dado);
                if (l3.prim == null) {
                    l3.prim = novo;
                    novo.prox = l3.prim;
                    ult = novo;
                } else {
                    ult.prox = novo;
                    novo.prox = l3.prim;
                    ult = novo;
                }

                p1 = p1.prox;
                if (p1 == this.prim) {
                    p1Terminou = true;
                }
            }

            if (!p2Terminou) {
                Elo novo = new Elo(p2.dado);
                if (l3.prim == null) {
                    l3.prim = novo;
                    novo.prox = l3.prim;
                    ult = novo;
                } else {
                    ult.prox = novo;
                    novo.prox = l3.prim;
                    ult = novo;
                }

                p2 = p2.prox;
                if (p2 == lista2.prim) {
                    p2Terminou = true;
                }
            }
        }

        return l3;
    }

    public static void main(String[] args) {
        Exercicio2 l1 = new Exercicio2();
        l1.insere(1);
        l1.insere(3);
        l1.insere(5);

        ListaCircular l2 = new ListaCircular();
        l2.insere(2);
        l2.insere(4);
        l2.insere(6);
        l2.insere(8);

        System.out.print("Lista 1 - ");
        l1.imprime();
        System.out.print("Lista 2 - ");
        l2.imprime();

        ListaCircular l3 = l1.merge(l2);
        System.out.print("Merge (Lista 3) - ");
        l3.imprime();
    }
}

