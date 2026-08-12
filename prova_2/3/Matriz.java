class Matriz {
    CelulaMat inicio;

    public void removerImpares(CelulaMat inicio) {
        CelulaMat linha = inicio;
        CelulaMat coluna = linha;

        while (linha != null) {
            while (coluna != null) {
                Celula atras = coluna.primeiro;
                Celula verificar = coluna.primeiro.prox;

                while (verificar != null) {
                    if (verificar.numero % 2 == 1) {
                        remover(verificar, atras, coluna);

                        verificar = atras.prox;
                    } else {
                        atras = atras.prox;
                        verificar = verificar.prox;
                    }
                }
                coluna = coluna.prox;
            }

            linha = linha.inf;
            if (linha != null) {
                coluna = linha;
            }
        }
    }
}

public void remover(Celula i, Celula atras, CelulaMat coluna) {
    Celula tmp = i;
    i = i.prox;
    atras.prox = i;

    if(atras.prox == null){
        coluna.ultimo = atras;
    }

    tmp.prox = null;
    tmp = null;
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

    public Celula(int elemento) {
        this.numero = elemento;
        prox = null;
    }

    public Celula() {
        this.numero = 0;
        this.prox = null;
    }

}