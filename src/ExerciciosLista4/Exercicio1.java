package ExerciciosLista4;

/**
 * Exercício 1:
 * Qual a complexidade do método tamanho() presente na classe Lista
 * disponibilizada?
 * É possível melhorá-lo? Caso seja possível, faça as alterações necessárias
 * para tal
 * e diga a complexidade do novo método.
 *
 * Resposta e Complexidade Computacional:
 * - Complexidade original do método tamanho(): O(N), onde N é o número de
 * elementos
 * na lista, pois o método original percorre todos os elos desde 'prim' até
 * 'null'
 * incrementando um contador a cada passo.
 * - É possível melhorá-lo? Sim. Basta adicionar um atributo inteiro (ex:
 * protected int qtd)
 * na classe Lista que armazena a quantidade atual de elementos, inicializado
 * com 0
 * no construtor, incrementado em O(1) a cada inserção e decrementado em O(1) a
 * cada
 * remoção bem-sucedida.
 * - Complexidade do novo método tamanho(): O(1) (tempo constante), pois apenas
 * retorna
 * o valor armazenado no atributo qtd, sem necessidade de percorrer a lista.
 * As operações insere (O(1)) e remove (O(N)) mantêm suas respectivas
 * complexidades
 * assintóticas originais, com complexidade de espaço adicional O(1).
 */
public class Exercicio1 extends Lista {
    protected int qtd;

    public Exercicio1() {
        super();
        qtd = 0;
    }

    @Override
    public void insere(int novo) {
        super.insere(novo);
        qtd++;
    }

    @Override
    public boolean remove(int elem) {
        if (super.remove(elem)) {
            qtd--;
            return true;
        }
        return false;
    }

    @Override
    public int tamanho() {
        return qtd;
    }

    public static void main(String[] args) {
        Exercicio1 lista = new Exercicio1();
        lista.insere(10);
        lista.insere(20);
        lista.insere(30);

        lista.imprime();
        System.out.println("Tamanho atual: " + lista.tamanho());

        lista.remove(20);
        lista.imprime();
        System.out.println("Tamanho após remoção: " + lista.tamanho());
    }
}
