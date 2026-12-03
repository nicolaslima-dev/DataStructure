package ExerciciosLista4;

/**
 * Exercício 7:
 * No desenvolvimento de um jogo, é necessário armazenar os inimigos que seu personagem
 * está enfrentando na fase. Implemente a classe Inimigo e a lista encadeada com os métodos:
 * - public void inserir(Inimigo inimigo);
 * - public Inimigo localizar(Inimigo inimigo);
 * - public int efetuarDano(Inimigo inimigo, double dano);
 * Considere que o método efetuarDano(Inimigo inimigo, double dano) remove o inimigo da
 * estrutura caso o dano sofrido reduza a vida do objeto inimigo a zero (ou menos).
 *
 * Complexidade Computacional:
 * Seja N o número de inimigos armazenados na lista encadeada:
 * - inserir(Inimigo inimigo): O(1), pois insere o novo elo diretamente no início da lista ('prim').
 * - localizar(Inimigo inimigo): O(N) no pior caso, pois percorre a lista encadeada sequencialmente
 *   até encontrar o inimigo procurado ou atingir o final da lista.
 * - efetuarDano(Inimigo inimigo, double dano): O(N) no pior caso, pois percorre a lista
 *   mantendo referência para o elo anterior ('ant') até localizar o inimigo; uma vez encontrado,
 *   atualiza sua vida em O(1) e, caso a vida seja reduzida a zero (ou menor), remove o elo
 *   ajustando os ponteiros em tempo constante O(1).
 * - Espaço: O(N) para armazenar os N inimigos na estrutura.
 */
public class Exercicio7 extends ListaGenerica<Exercicio7.Inimigo> {

    public static class Inimigo {
        private int vida;
        private double danoPorSegundo;

        public Inimigo(int vida, double danoPorSegundo) {
            this.vida = vida;
            this.danoPorSegundo = danoPorSegundo;
        }

        public void setVida(int vida) {
            this.vida = vida;
        }

        public int getVida() {
            return vida;
        }

        public void setDanoPorSegundo(double danoPorSegundo) {
            this.danoPorSegundo = danoPorSegundo;
        }

        public double getDanoPorSegundo() {
            return danoPorSegundo;
        }

        @Override
        public String toString() {
            return String.format("Inimigo[vida=%d, dps=%.1f]", vida, danoPorSegundo);
        }
    }

    public void inserir(Inimigo inimigo) {
        this.insere(inimigo);
    }

    public Inimigo localizar(Inimigo inimigo) {
        for (Elo p = prim; p != null; p = p.prox) {
            if (p.dado.equals(inimigo)) {
                return p.dado;
            }
        }
        return null;
    }

    public int efetuarDano(Inimigo inimigo, double dano) {
        Elo p;
        Elo ant = null;

        for (p = prim; (p != null && !p.dado.equals(inimigo)); p = p.prox) {
            ant = p;
        }

        if (p == null) {
            return -1;
        }

        int novaVida = (int) Math.round(p.dado.getVida() - dano);
        if (novaVida <= 0) {
            p.dado.setVida(0);
            if (p == prim) {
                prim = prim.prox;
            } else {
                ant.prox = p.prox;
            }
            p = null;
            return 0;
        } else {
            p.dado.setVida(novaVida);
            return novaVida;
        }
    }

    public static void main(String[] args) {
        Exercicio7 listaInimigos = new Exercicio7();

        Inimigo orc = new Inimigo(100, 15.5);
        Inimigo goblin = new Inimigo(40, 8.0);
        Inimigo dragao = new Inimigo(500, 75.0);

        listaInimigos.inserir(orc);
        listaInimigos.inserir(goblin);
        listaInimigos.inserir(dragao);

        listaInimigos.imprime();

        System.out.println("Localizando Goblin: " + listaInimigos.localizar(goblin));
        System.out.println("Dano de 25 no Orc -> Vida restante: " + listaInimigos.efetuarDano(orc, 25));
        System.out.println("Dano de 40 no Goblin -> Vida restante: " + listaInimigos.efetuarDano(goblin, 40));

        listaInimigos.imprime();
    }
}

