package ExerciciosLista4;

public class Lista {
    protected Elo prim;

    protected class Elo {
        protected int dado;
        protected Elo prox;

        public Elo() {
            prox = null;
        }

        public Elo(int elem) {
            dado = elem;
            prox = null;
        }

        public Elo(int elem, Elo proxElem) {
            dado = elem;
            prox = proxElem;
        }
    }

    public Lista() {
        prim = null;
    }

    public boolean vazia() {
        return prim == null;
    }

    public void insere(int novo) {
        Elo p = new Elo(novo);
        p.prox = prim;
        prim = p;
    }

    public boolean busca(int elem) {
        Elo p;

        for (p = prim; p != null; p = p.prox) {
            if (p.dado == elem)
                return true;
        }

        return false;
    }

    public boolean buscaRecursiva(int elem) {
        if (this.vazia())
            return false;

        return buscaRecursiva(elem, prim);
    }

    private boolean buscaRecursiva(int elem, Elo p) {
        if (p == null)
            return false;

        if (p.dado == elem)
            return true;

        return buscaRecursiva(elem, p.prox);
    }

    public boolean remove(int elem) {
        Elo p;
        Elo ant = null;

        for (p = prim; ((p != null) && (p.dado != elem)); p = p.prox)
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
        Elo p;

        System.out.println("Elementos da lista:");

        for (p = prim; p != null; p = p.prox) {
            System.out.print(p.dado + " ");
        }

        System.out.println();
    }

    public void imprimeRecursivo() {
        System.out.println("Elementos da lista:");

        if (this.vazia())
            return;

        imprimeRecursivo(prim);

        System.out.println();
    }

    private void imprimeRecursivo(Elo p) {
        if (p == null)
            return;

        System.out.print(p.dado + " ");

        imprimeRecursivo(p.prox);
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

    public int tamanhoRecursivo() {
        if (this.vazia())
            return 0;

        return tamanhoRecursivo(prim);
    }

    private int tamanhoRecursivo(Elo p) {
        if (p == null)
            return 0;

        return 1 + tamanhoRecursivo(p.prox);
    }
}

