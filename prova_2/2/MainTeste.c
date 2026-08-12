#include <stdio.h>
#include <stdlib.h>

typedef struct
{
    int numero;
    Celula *prox;
} Celula;

typedef struct
{
    int numero;
    CelulaMatriz *prox, *ant;
    CelulaMatriz *sup, *inf;
} CelulaMatriz;

typedef struct
{
    int numero;
    No *esq, *dir;
} No;

Celula *encontrarRepetidos(No *raiz, CelulaMatriz *inicio)
{
    Celula *cabeca = (Celula *)malloc(sizeof(Celula));
    cabeca->prox = NULL;
    CelulaMatriz *linha = inicio;
    CelulaMatriz *coluna = linha;

    while (linha->inf != NULL)
    {
        while (coluna->prox != NULL)
        {
            andarArv(cabeca, raiz, coluna);
            coluna = coluna->prox;
        }
        linha = linha->inf;
        coluna = linha;
    }

    return cabeca;
}

void andarArv(Celula *cabeca, No *i, CelulaMatriz *coluna)
{
    if (i != NULL)
    {
        if (coluna->numero == i->numero)
        {
            cabeca = inserirDec(cabeca, i->numero);
        }
        else if (coluna->numero < i->numero)
        {
            andarArv(cabeca, i->esq, coluna);
        }
        else
        {
            andarArv(cabeca, i->dir, coluna);
        }
    }
}

Celula *inserirDec(Celula *cabeca, int x)
{
    Celula *nova = (Celula *)malloc(sizeof(Celula));
    nova->numero = x;
    nova->prox = NULL;

    if (cabeca->prox == NULL)
    {
        cabeca->prox = nova;
        return cabeca;
    }

    Celula *i = cabeca->prox;
    if (nova->numero > i->numero)
    {
        nova->prox = i;
        cabeca->prox = nova;
        return cabeca;
    }

    Celula* j = i->prox;
    while (j != NULL)
    {
        if(j->prox == NULL && nova->numero < j->numero){
            j->prox = nova;
        }
        else if(nova->numero > j->numero){
            nova->prox = j;
            i->prox = nova;
        }
        else if(nova->numero < j->numero){
            j = j->prox;
            i = i->prox;
        }
    }

    return cabeca;
}