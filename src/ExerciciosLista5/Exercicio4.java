package ExerciciosLista5;

/**
 * Exercício 4:
 * Para a classe ListaDuplamente, crie um método que troque a posição de dois elos
 * cujas posições na lista são passadas como parâmetros.
 * Protótipo: public void trocaElos(int indiceElo1, int indiceElo2);
 *
 * Complexidade Computacional:
 * Seja N o número de elementos na lista duplamente encadeada.
 * Para localizar os elos nas posições `indiceElo1` e `indiceElo2`, percorremos a lista
 * a partir de `prim` até o maior dos dois índices, realizando no máximo max(indiceElo1, indiceElo2)
 * passos, que no pior caso é O(N).
 * Uma vez localizados os dois elos, o reajuste das referências `ant` e `prox` envolve
 * apenas atribuições de ponteiros em quantidade constante, tendo custo O(1).
 * Portanto, a complexidade de tempo no pior caso é O(N) e a de espaço auxiliar é O(1).
 */
public class Exercicio4 extends ListaDuplamente {

    public void trocaElos(int indiceElo1, int indiceElo2) {
        if (indiceElo1 < 0 || indiceElo2 < 0 || indiceElo1 == indiceElo2 || vazia()) {
            return;
        }

        if (indiceElo1 > indiceElo2) {
            int temp = indiceElo1;
            indiceElo1 = indiceElo2;
            indiceElo2 = temp;
        }

        Elo elo1 = null;
        Elo elo2 = null;
        Elo atual = prim;
        int i = 0;

        while (atual != null && (elo1 == null || elo2 == null)) {
            if (i == indiceElo1) {
                elo1 = atual;
            }
            if (i == indiceElo2) {
                elo2 = atual;
            }
            atual = atual.prox;
            i++;
        }

        if (elo1 == null || elo2 == null) {
            return;
        }

        if (elo1.prox == elo2) {
            Elo ant1 = elo1.ant;
            Elo prox2 = elo2.prox;

            if (ant1 != null) {
                ant1.prox = elo2;
            } else {
                prim = elo2;
            }

            if (prox2 != null) {
                prox2.ant = elo1;
            }

            elo2.ant = ant1;
            elo2.prox = elo1;
            elo1.ant = elo2;
            elo1.prox = prox2;
        }
        else {
            Elo ant1 = elo1.ant;
            Elo prox1 = elo1.prox;
            Elo ant2 = elo2.ant;
            Elo prox2 = elo2.prox;

            if (ant1 != null) {
                ant1.prox = elo2;
            } else {
                prim = elo2;
            }
            if (prox1 != null) {
                prox1.ant = elo2;
            }

            if (ant2 != null) {
                ant2.prox = elo1;
            } else {
                prim = elo1;
            }
            if (prox2 != null) {
                prox2.ant = elo1;
            }

            elo1.ant = ant2;
            elo1.prox = prox2;
            elo2.ant = ant1;
            elo2.prox = prox1;
        }
    }

    public static void main(String[] args) {
        Exercicio4 lista = new Exercicio4();
        lista.insere(50);
        lista.insere(40);
        lista.insere(30);
        lista.insere(20);
        lista.insere(10);

        System.out.print("Lista original - ");
        lista.imprime();

        System.out.println("Trocando índices 1 (20) e 3 (40):");
        lista.trocaElos(1, 3);
        lista.imprime();
        lista.imprimeReversa();

        System.out.println("Trocando índices adjacentes 0 (10) e 1 (40):");
        lista.trocaElos(0, 1);
        lista.imprime();
        lista.imprimeReversa();
    }
}

