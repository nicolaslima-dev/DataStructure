package ExerciciosLista4;

/**
 * Exercício 5:
 * Suponha agora uma derivação do exercício anterior, em que se deseje reverter uma frase
 * usando listas encadeadas. Além de inverter a ordem da frase em si, também se deseja
 * inverter a ordem das letras de cada palavra individualmente. Implemente então um método
 * para realizar essa tarefa. Note que cada letra de cada palavra deve estar armazenada em um
 * objeto Elo da lista. Tem-se liberdade para pensar na melhor forma de modelar tal problema.
 *
 * Complexidade Computacional:
 * Modelou-se a frase como uma lista encadeada de tokens (ListaGenerica<ListaGenerica<Character>>),
 * onde cada elo da lista externa representa uma palavra/pontuação, que por sua vez é
 * uma lista encadeada em que cada Elo armazena um Character (letra).
 * Seja P o número de palavras/tokens na frase e C o número total de caracteres (soma dos
 * tamanhos de todas as palavras).
 * - Para cada uma das P palavras, invertemos os ponteiros da lista interna de caracteres
 *   percorrendo suas letras uma única vez, somando O(C) operações ao todo.
 * - Em seguida, invertemos os ponteiros da lista externa de palavras em O(P) operações.
 * Portanto, a complexidade de tempo total para reverter a frase e as letras de cada
 * palavra é O(P + C) = O(C) (linear no número total de caracteres), e a complexidade
 * de espaço auxiliar para a inversão in-place é O(1).
 */
public class Exercicio5 extends ListaGenerica<ListaGenerica<Character>> {

    public void adicionaToken(String token) {
        ListaGenerica<Character> caracteres = new ListaGenerica<>();
        for (int i = 0; i < token.length(); i++) {
            caracteres.insereFim(token.charAt(i));
        }
        this.insereFim(caracteres);
    }

    private void inverteCaracteres(ListaGenerica<Character> palavra) {
        ListaGenerica<Character>.Elo ant = null;
        ListaGenerica<Character>.Elo atual = palavra.prim;
        ListaGenerica<Character>.Elo prox;

        while (atual != null) {
            prox = atual.prox;
            atual.prox = ant;
            ant = atual;
            atual = prox;
        }

        palavra.prim = ant;
    }

    public void reverterFrase() {
        Elo ant = null;
        Elo atual = this.prim;
        Elo prox;

        while (atual != null) {
            inverteCaracteres(atual.dado);
            prox = atual.prox;
            atual.prox = ant;
            ant = atual;
            atual = prox;
        }

        this.prim = ant;
    }

    public String retornaFrase() {
        StringBuilder sb = new StringBuilder();

        for (Elo p = prim; p != null; p = p.prox) {
            for (ListaGenerica<Character>.Elo c = p.dado.prim; c != null; c = c.prox) {
                sb.append(c.dado);
            }
            if (p.prox != null) {
                sb.append(" ");
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        Exercicio5 frase = new Exercicio5();
        frase.adicionaToken("Estrutura");
        frase.adicionaToken("de");
        frase.adicionaToken("Dados");
        frase.adicionaToken("I");

        System.out.println("Frase original: " + frase.retornaFrase());

        frase.reverterFrase();

        System.out.println("Frase revertida: " + frase.retornaFrase());
    }
}

