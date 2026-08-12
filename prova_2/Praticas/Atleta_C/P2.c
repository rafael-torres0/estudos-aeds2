#include <stdio.h>
#include <stdlib.h>

typedef struct Atleta
{
    int peso;
    char nome[51];
} Atleta;

int compareTo(char jNome[], char pivoNome[])
{
    int i = 0;
    while (jNome[i] != '\0' && pivoNome[i] != '\0' && jNome[i] == pivoNome[i])
    {
        i++;
    }
    
    if (jNome[i] < pivoNome[i])
        return -1;
    else if (jNome[i] > pivoNome[i])
        return 1;
    else
        return 0;
}

int comparar(Atleta j, Atleta pivo)
{
    int resp = 0;

    if (j.peso != pivo.peso)
    {
        if (j.peso > pivo.peso)
        {
            resp = 1;
        }
    }
    else
    {
        if (compareTo(j.nome, pivo.nome) < 0)
        {
            resp = 1;
        }
    }

    return resp;
}

int particionar(Atleta atl[], int inicio, int fim)
{
    Atleta pivo = atl[fim];
    int i = inicio - 1;

    for (int j = inicio; j < fim; j++)
    {
        if (comparar(atl[j], pivo) == 1)
        {
            i++;
            Atleta tmp = atl[i];
            atl[i] = atl[j];
            atl[j] = tmp;
        }
    }
    Atleta tmp = atl[i + 1];
    atl[i + 1] = atl[fim];
    atl[fim] = tmp;

    return i + 1;
}

void quickSort(Atleta atl[], int inicio, int fim)
{
    if (inicio < fim)
    {
        int posPivo = particionar(atl, inicio, fim);
        quickSort(atl, inicio, posPivo - 1);
        quickSort(atl, posPivo + 1, fim);
    }
}

int main()
{
    Atleta atl[100];
    int c = 0;

    while (scanf("%50s %d", atl[c].nome, &atl[c].peso) == 2 && c < 100)
    {
        c++;
    }

    quickSort(atl, 0, c-1);

    for (int i = 0; i < c; i++)
    {
        printf("%s %i\n", atl[i].nome, atl[i].peso);
    }
}