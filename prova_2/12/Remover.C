#include <stdio.h>
#include <stdlib.h>

typedef struct Celula {
    int elemento;
    struct Celula *inf, *sup, *esq, *dir;
} Celula;

typedef struct {
    int linhas, colunas;
    Celula *inicio;
} Matriz;

void removerUltimaColuna(Matriz *matriz) {
    Celula* coluna = matriz->inicio;
    while(coluna->dir != NULL){
        coluna = coluna->dir;
    }
    Celula* linha = coluna;
    while (linha != NULL)
    {
        if(linha-> esq != NULL){
            Celula* atras = linha->esq;
            atras->dir = NULL;
        }
        Celula* acima = linha;
        linha = linha->inf;
        acima->inf = NULL;
        free(acima);
    }
    matriz->colunas--;
    if(matriz->colunas == 0){
        matriz->inicio = NULL;
    }    
}