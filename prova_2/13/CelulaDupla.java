class CelulaDupla {
    int elemento;
    CelulaDupla prox, ant;
}

CelulaDupla intercalarReverso(CelulaDupla c1, CelulaDupla c2) {
    CelulaDupla c3 = new CelulaDupla();
    c3.ant = c3.prox = null;
    CelulaDupla i3 = c3;
    CelulaDupla i1 = c1;
    CelulaDupla i2 = c2;
    while (i1.prox != null) {
        i1 = i1.prox;
    }
    while (i2.prox != null) {
        i2 = i2.prox;
    }

    while (i1 != c1 || i2 != c2) {
        if(i1 != c1){
            c3.prox = new CelulaDupla();
            c3.prox.elemento = i1.elemento;
            c3.prox.ant = c3;

            c3 = c3.prox;
            i1 = i1.ant;
        }
        if(i2 != c2){
            c3.prox = new CelulaDupla();
            c3.prox.elemento = i2.elemento;
            c3.prox.ant = c3;

            c3 = c3.prox;
            i2 = i2.ant;
        }
    }
    return i3;
}