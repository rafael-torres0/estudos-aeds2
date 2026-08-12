class Matriz {
    CelulaMat inicio;

    public void removerImp(CelulaMat inicio) {
        CelulaMat linha = inicio;
        CelulaMat coluna = linha;

        while (linha != null) {
            while (coluna != null) {
                removerImpLista(coluna);
                coluna = coluna.prox;
            }
            linha = linha.inf;
            coluna = linha;
        }
    }

    public void removerImpLista(CelulaMat lista) {
        Celula i = lista.primeiro;

        if (i.prox == null && i.numero % 2 > 0) {
            lista.primeiro.prox = null;
        } else {
            Celula j = i.prox;

            while (j != null) {
                if (j.numero % 2 > 0) {
                    if (j.prox == null) {
                        i.prox = null;
                        j = null;
                        lista.ultimo = i;
                    } else {
                        Celula tmp = j;

                        j = j.prox;
                        i.prox = j;
                        tmp.prox = null;
                    }
                } else {
                    j = j.prox;
                    i = i.prox;
                }
            }
        }
    }
}

class CelulaMat {
    CelulaMat prox, ant, sup, inf;
    Celula primeiro, ultimo;

    public CelulaMat() {
        prox = ant = sup = inf = null;
        primeiro = ultimo = new Celula();
    }
}

class Celula {
    int numero;
    Celula prox;

    public Celula() {
        this(0);
    }

    public Celula(int elemento) {
        this.numero = elemento;
        prox = null;
    }
}