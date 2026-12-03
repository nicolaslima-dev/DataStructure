package ExerciciosLista4;

/**
 * Exercício 6:
 * Um diretório é uma lista de arquivos e outros diretórios. Assim sendo, crie um programa
 * que receba o nome de um diretório e imprima o nome de todos os arquivos e outros diretórios
 * contidos naquele, de modo que o conteúdo de cada diretório seja recursivamente listado (de
 * forma indentada) sob o nome do diretório pai.
 * Seu programa deve ter apenas um comando System.out.println(diretorio) para produzir a saída esperada.
 *
 * Complexidade Computacional:
 * Seja N o número total de entidades (soma de todos os diretórios e arquivos na hierarquia)
 * e H a profundidade máxima da árvore de diretórios.
 * - Inserção de item em um diretório (adiciona): O(K), onde K é a quantidade de itens
 *   já presentes naquele diretório específico (inserção no fim da ListaGenerica).
 * - Impressão da estrutura (toString): Percorre recursivamente em pré-ordem (DFS) cada
 *   diretório e arquivo exatamente uma vez, aplicando a indentação correspondente ao nível.
 *   Portanto, a complexidade de tempo é O(N * H) (ou O(N) desconsiderando o tamanho da
 *   string de tabulação por nível), e a complexidade de espaço na pilha de recursão é O(H),
 *   com espaço O(N * H) para a construção da String de saída.
 */
public class Exercicio6 {

    public static abstract class Entrada {
        protected String nome;

        public Entrada(String nome) {
            this.nome = nome;
        }

        public String getNome() {
            return nome;
        }

        public abstract String formatar(int nivel);

        protected String gerarIndentacao(int nivel) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < nivel; i++) {
                sb.append("\t");
            }
            return sb.toString();
        }

        @Override
        public String toString() {
            return formatar(0);
        }
    }

    public static class Arquivo extends Entrada {
        public Arquivo(String nome) {
            super(nome);
        }

        @Override
        public String formatar(int nivel) {
            return gerarIndentacao(nivel) + nome;
        }
    }

    public static class Diretorio extends Entrada {
        private ListaGenerica<Entrada> conteudo;

        public Diretorio(String nome) {
            super(nome);
            this.conteudo = new ListaGenerica<>();
        }

        public void adiciona(Entrada entrada) {
            this.conteudo.insereFim(entrada);
        }

        @Override
        public String formatar(int nivel) {
            StringBuilder sb = new StringBuilder();
            int proximoNivel = nivel;

            if (nome != null && !nome.isEmpty()) {
                sb.append(gerarIndentacao(nivel)).append(nome);
                proximoNivel = nivel + 1;
            }

            if (conteudo.vazia()) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(gerarIndentacao(proximoNivel)).append("(Pasta Vazia)");
            } else {
                for (ListaGenerica<Entrada>.Elo p = conteudo.prim; p != null; p = p.prox) {
                    if (sb.length() > 0) {
                        sb.append("\n");
                    }
                    sb.append(p.dado.formatar(proximoNivel));
                }
            }

            return sb.toString();
        }
    }

    public static void main(String[] args) {
        Diretorio diretorio = new Diretorio("");

        Diretorio jogos = new Diretorio("Jogos");
        jogos.adiciona(new Arquivo("Campo Minado"));
        jogos.adiciona(new Arquivo("Paciência"));
        jogos.adiciona(new Arquivo("World of Warcraft"));

        Diretorio faculdade = new Diretorio("Faculdade");
        faculdade.adiciona(new Arquivo("EDD1"));
        faculdade.adiciona(new Arquivo("EDD2"));
        faculdade.adiciona(new Arquivo("AA"));

        Diretorio aces = new Diretorio("ACEs");
        aces.adiciona(new Arquivo("ACE1"));
        aces.adiciona(new Arquivo("ACE2"));
        aces.adiciona(new Arquivo("ACE3"));
        faculdade.adiciona(aces);
        faculdade.adiciona(new Arquivo("TPD"));

        Diretorio filmes = new Diretorio("Filmes");

        Diretorio superHeroicos = new Diretorio("Super-heróicos");
        Diretorio marvel = new Diretorio("Marvel");
        marvel.adiciona(new Arquivo("Vingadores"));
        marvel.adiciona(new Arquivo("Homem-Aranha"));
        Diretorio dc = new Diretorio("DC");
        dc.adiciona(new Arquivo("Superman"));
        superHeroicos.adiciona(marvel);
        superHeroicos.adiciona(dc);

        Diretorio drama = new Diretorio("Drama");
        drama.adiciona(new Arquivo("Brilho Eterno de Uma Mente Sem Lembranças"));

        Diretorio comediasRomanticas = new Diretorio("Comédias Românticas");

        filmes.adiciona(superHeroicos);
        filmes.adiciona(drama);
        filmes.adiciona(comediasRomanticas);

        diretorio.adiciona(jogos);
        diretorio.adiciona(faculdade);
        diretorio.adiciona(filmes);

        System.out.println(diretorio);
    }
}

