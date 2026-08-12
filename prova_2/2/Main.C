#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>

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

No *buscarNaArvore(No *i, int y)
{
    if (i == NULL)
    {
        return NULL;
    }
    if (y == i->numero)
    {
        return i;
    }
    else if (y < i->numero)
    {
        return buscarNaArvore(i->esq, y);
    }
    else
    {
        return buscarNaArvore(i->dir, y);
    }
}

Celula *inserirDecresente(Celula *cabeca, int num)
{
    Celula *nova = malloc(sizeof(Celula));
    nova->numero = num;
    nova->prox = NULL;

    if (cabeca == NULL)
    {
        cabeca = nova;
    }
    else if (num > cabeca->numero)
    {
        Celula *tmp = cabeca;

        cabeca = nova;
        nova->prox = tmp;
    }
    else
    {
        Celula *atras = cabeca;
        Celula *i = atras->prox;

        while (atras != NULL)
        {
            if (i == NULL)
            {
                atras->prox = nova;
                break;
            }
            else if (num >= i->numero && num <= atras->numero)
            {
                nova->prox = i;
                atras->prox = nova;
                break;
            }
            else
            {
                atras = atras->prox;
                i = i->prox;
            }
        }
    }
    return cabeca;
}

Celula *encontrarRepetidos(No *raiz, CelulaMatriz *inicio)
{
    Celula *cabecaLista = NULL;
    CelulaMatriz *linha = inicio;

    while (linha != NULL)
    {
        CelulaMatriz *coluna = linha;
        while (coluna != NULL)
        {
            No *encontrado = buscarNaArvore(raiz, coluna->numero);

            if (encontrado != NULL)
            {
                cabecaLista = inserirDecrescente(cabecaLista, encontrado->numero);
            }

            coluna = coluna->prox;
        }
        linha = linha->inf;
    }
    return cabecaLista;
}