class Lista {
    CelulaLista inicio;
    CelulaLista fim;

    public CelulaLista maiorPilha() {
        CelulaLista atual = inicio;
        if(atual.prox == null)
            return atual;
        CelulaLista depois = atual.prox; 


        while (depois != null) {
            atual = Comparar(atual, depois);
            depois = depois.prox;
        }
        return atual;
    }

    public CelulaLista Comparar(CelulaLista atual, CelulaLista depois) {
        int tam1 = 0, tam2 = 0;
        CelulaPilha i1 = atual.topo;
        CelulaPilha i2 = depois.topo;

        while (i1 != null) {
            tam1++;
            i1 = i1.prox;
        }

        while (i2 != null) {
            tam2++;
            i2 = i2.prox;
        }

        if (tam1 >= tam2) {
            return atual;
        } else {
            return depois;
        }
    }
}

class CelulaLista {
    CelulaPilha topo;
    CelulaLista prox;
}

class CelulaPilha {
    int elemento;
    CelulaPilha prox;
}