class Lista {
    CelulaLista inicio;
    CelulaLista fim;

    CelulaLista maiorPilha() {
        CelulaLista i = inicio;
        CelulaPilha pilhaI = i.topo;
        int maiorTam = 0;

        while (pilhaI != null) {
            maiorTam++;
            pilhaI = pilhaI.prox;
        }

        if (i.prox == null) {
            return i;
            
        } else {
            CelulaLista j = i.prox;

            while (j != null) {
                CelulaPilha pilhaJ = j.topo;
                int tamJ = 0;

                while (pilhaJ != null) {
                    tamJ++;
                    pilhaJ = pilhaJ.prox;
                }
                if (maiorTam < tamJ) {
                    maiorTam = tamJ;
                    i = j;
                }
                j = j.prox;
            }
        }
        return i;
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