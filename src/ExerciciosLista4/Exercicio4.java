package ExerciciosLista4;

/**
 * Exercício 4:
 * Suponha que uma frase é representada por uma lista encadeada, sendo que cada elo
 * contém uma string representando um token, isto é, um caracter de pontuação ou uma palavra.
 * Escreva um algoritmo para retornar a frase inteira.
 *
 * Complexidade Computacional:
 * Seja N o número de tokens (elos) na lista encadeada e L a soma dos comprimentos de
 * todas as strings armazenadas nos elos.
 * O método percorre cada um dos N elos da lista uma única vez. Para cada elo, verifica
 * se o próximo token é um sinal de pontuação que não deve ser precedido de espaço
 * (operação O(1)) e anexa o token a um StringBuilder.
 * Portanto, a complexidade de tempo é O(N) em relação ao número de elos — ou O(L)
 * considerando a quantidade total de caracteres copiados para formar a String final —
 * e a complexidade de espaço auxiliar é O(L) para armazenar a frase retornada.
 */
public class Exercicio4 extends ListaGenerica<String> {

    private boolean ehPontuacaoSemEspacoAntes(String token) {
        if (token == null || token.length() != 1) {
            return false;
        }
        char c = token.charAt(0);
        return c == ',' || c == '.' || c == '!' || c == '?' || c == ';' || c == ':' || c == ')' || c == ']';
    }

    private boolean ehPontuacaoSemEspacoDepois(String token) {
        if (token == null || token.length() != 1) {
            return false;
        }
        char c = token.charAt(0);
        return c == '(' || c == '[';
    }

    public String retornaFrase() {
        StringBuilder frase = new StringBuilder();

        for (Elo p = prim; p != null; p = p.prox) {
            frase.append(p.dado);

            if (p.prox != null) {
                if (!ehPontuacaoSemEspacoAntes(p.prox.dado) && !ehPontuacaoSemEspacoDepois(p.dado)) {
                    frase.append(" ");
                }
            }
        }

        return frase.toString();
    }

    public static void main(String[] args) {
        Exercicio4 fraseLista = new Exercicio4();
        fraseLista.insereFim("Olá");
        fraseLista.insereFim(",");
        fraseLista.insereFim("mundo");
        fraseLista.insereFim("!");
        fraseLista.insereFim("Estrutura");
        fraseLista.insereFim("de");
        fraseLista.insereFim("Dados");
        fraseLista.insereFim("é");
        fraseLista.insereFim("muito");
        fraseLista.insereFim("legal");
        fraseLista.insereFim(".");

        System.out.println("Frase reconstruída: " + fraseLista.retornaFrase());
    }
}

