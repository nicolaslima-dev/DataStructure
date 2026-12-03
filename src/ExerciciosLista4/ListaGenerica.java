package ExerciciosLista4;

public class ListaGenerica<T> {
    protected Elo prim;

    protected class Elo {
        protected T dado;
        protected Elo prox;

        public Elo() {
            prox = null;
        }

        public Elo(T elem) {
            dado = elem;
            prox = null;
        }

        public Elo(T elem, Elo proxElem) {
            dado = elem;
            prox = proxElem;
        }
    }

    public ListaGenerica() {
        prim = null;
    }

    public boolean vazia() {
        return prim == null;
    }

    public void insere(T novo) {
        Elo p = new Elo(novo);
        p.prox = prim;
        prim = p;
    }

    public void insereFim(T novo) {
        Elo q = new Elo(novo);
        if (prim == null) {
            prim = q;
            return;
        }
        Elo p = prim;
        while (p.prox != null) {
            p = p.prox;
        }
        p.prox = q;
    }

    public boolean busca(T elem) {
        for (Elo p = prim; p != null; p = p.prox) {
            if (p.dado.equals(elem))
                return true;
        }
        return false;
    }

    public boolean remove(T elem) {
        Elo p;
        Elo ant = null;

        for (p = prim; ((p != null) && (!p.dado.equals(elem))); p = p.prox)
            ant = p;

        if (p == null)
            return false;

        if (p == prim)
            prim = prim.prox;
        else
            ant.prox = p.prox;

        p = null;

        return true;
    }

    public void imprime() {
        System.out.println("Elementos da lista:");

        for (Elo p = prim; p != null; p = p.prox) {
            System.out.print(p.dado + " ");
        }

        System.out.println();
    }

    public int tamanho() {
        int tam = 0;
        Elo p = prim;

        while (p != null) {
            tam++;
            p = p.prox;
        }

        return tam;
    }
}

