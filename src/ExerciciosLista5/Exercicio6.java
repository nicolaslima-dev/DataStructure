package ExerciciosLista5;

/**
 * Exercício 6:
 * Modelagem Orientada a Objetos de uma central de atendimento telefônico onde as
 * chamadas são colocadas em uma fila de espera obedecendo à prioridade definida pelo
 * custo (as mais caras são atendidas primeiro) e, em caso de empate no custo,
 * respeitando a ordem de chegada (FIFO). Implementada adaptando a classe ListaDuplamente.
 *
 * Complexidade Computacional:
 * Considere N o número de chamadas atualmente na fila de espera:
 * - Inserção na fila (enfileira / insere): Percorre a lista duplamente encadeada
 *   a partir do início enquanto o custo da chamada na fila for maior ou igual ao custo
 *   da nova chamada (p.dado.getCusto() >= nova.getCusto()). Isso garante que a nova
 *   chamada fique antes das chamadas mais baratas, mas depois das chamadas de mesmo
 *   custo que chegaram antes (mantendo a ordem de chegada em caso de empate).
 *   No pior caso, percorre todos os N elementos, resultando em complexidade O(N).
 * - Atendimento / Remoção (atendeChamada / remove): Como a fila já é mantida
 *   ordenada do maior para o menor custo, a chamada de maior prioridade está sempre
 *   no início da lista (prim). A remoção do primeiro elo é feita em tempo constante O(1).
 * - Espaço: O(N) para armazenar as N chamadas na lista.
 */
public class Exercicio6 {

    public static class Chamada {
        private String idOrigem;
        private double custo;
        private int ordemChegada;

        public Chamada(String idOrigem, double custo, int ordemChegada) {
            this.idOrigem = idOrigem;
            this.custo = custo;
            this.ordemChegada = ordemChegada;
        }

        public String getIdOrigem() {
            return idOrigem;
        }

        public double getCusto() {
            return custo;
        }

        public int getOrdemChegada() {
            return ordemChegada;
        }

        @Override
        public String toString() {
            return String.format("[Chamada #%d | Origem: %s | Custo: R$ %.2f]",
                    ordemChegada, idOrigem, custo);
        }
    }

    public static class FilaPrioridadeChamadas {
        protected Elo prim;
        private int contadorChegada;

        protected class Elo {
            protected Chamada dado;
            protected Elo ant;
            protected Elo prox;

            public Elo(Chamada elem) {
                this.dado = elem;
                this.ant = null;
                this.prox = null;
            }
        }

        public FilaPrioridadeChamadas() {
            this.prim = null;
            this.contadorChegada = 0;
        }

        public boolean vazia() {
            return prim == null;
        }

        /**
         * Insere uma nova chamada na fila de acordo com seu custo (decrescente).
         * Em caso de empate no custo, mantém a ordem de chegada (insere após as de mesmo custo).
         * Complexidade: O(N) no pior caso.
         */
        public void receberChamada(String idOrigem, double custo) {
            contadorChegada++;
            Chamada novaChamada = new Chamada(idOrigem, custo, contadorChegada);
            Elo novo = new Elo(novaChamada);

            if (prim == null || novaChamada.getCusto() > prim.dado.getCusto()) {
                novo.prox = prim;
                if (prim != null) {
                    prim.ant = novo;
                }
                prim = novo;
                return;
            }

            Elo atual = prim;
            while (atual.prox != null && atual.prox.dado.getCusto() >= novaChamada.getCusto()) {
                atual = atual.prox;
            }

            novo.prox = atual.prox;
            novo.ant = atual;
            if (atual.prox != null) {
                atual.prox.ant = novo;
            }
            atual.prox = novo;
        }

        /**
         * Atende (remove e retorna) a chamada de maior prioridade (início da fila).
         * Complexidade: O(1).
         */
        public Chamada atenderChamada() {
            if (vazia()) {
                return null;
            }

            Chamada atendida = prim.dado;
            prim = prim.prox;

            if (prim != null) {
                prim.ant = null;
            }

            return atendida;
        }

        public void imprimeFila() {
            System.out.println("Fila de espera de chamadas (por prioridade):");
            if (vazia()) {
                System.out.println("  (Fila vazia)");
                return;
            }
            for (Elo p = prim; p != null; p = p.prox) {
                System.out.println("  -> " + p.dado);
            }
        }
    }

    public static void main(String[] args) {
        FilaPrioridadeChamadas central = new FilaPrioridadeChamadas();

        central.receberChamada("Local - Bairro A", 1.50);
        central.receberChamada("Interurbano - Estado X", 8.00);
        central.receberChamada("Local - Bairro B", 1.50);
        central.receberChamada("Internacional - País Z", 25.00);
        central.receberChamada("Interurbano - Estado Y", 8.00);

        central.imprimeFila();

        System.out.println("\nIniciando atendimento:");
        while (!central.vazia()) {
            System.out.println("Atendendo: " + central.atenderChamada());
        }
    }
}

