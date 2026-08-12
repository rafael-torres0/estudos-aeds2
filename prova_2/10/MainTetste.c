#include <stdio.h>
#include <stdlib.h>

typedef struct CelulaDupla {
    int elemento;              // Elemento inserido na célula.
    struct CelulaDupla* prox; // Aponta a célula prox.
    struct CelulaDupla* ant;  // Aponta a célula anterior.
} CelulaDupla;

CelulaDupla* novaCelulaDupla(int elemento) {
    CelulaDupla* nova = (CelulaDupla*) malloc(sizeof(CelulaDupla));
    nova->elemento = elemento;
    nova->ant = nova->prox = NULL;
    return nova;
}

// LISTA PROPRIAMENTE DITA ===============================

CelulaDupla* primeiro;

void inserirFim(int x) {
    CelulaDupla* nova = novaCelulaDupla(x);
    CelulaDupla* ult = primeiro->ant;

    ult->prox = nova;
    nova->ant = ult;
    primeiro->ant = nova;
    nova->prox = primeiro;
}