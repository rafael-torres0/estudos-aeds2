public class TreeSortTeste {
    int[] array;
    No raiz;
    int pos = 0;

    public void TreeSort(int[] array, No raiz) {
        int tam = array.length;
        for (int i = 0; i < tam; i++) {
            raiz = inserir(array[i], raiz);
        }
        ordenar(raiz, array);
    }

    public No inserir(int x, No i) {
        No novo = new No();
        novo.elemento = x;
        if (i == null) {
            i = novo;
            i.esq = i.dir = null;
            return i;
        } else if (x < i.elemento) {
            i.esq = inserir(x, i.esq);
        } else if (x > i.elemento) {
            i.dir = inserir(x, i.dir);
        }
        return i;
    }

    public void ordenar(No i, int array[]) {
        if (i != null) {
            ordenar(i.esq, array);
            array[pos] = i.elemento;
            pos++;
            ordenar(i.dir, array);
        }
    }
}

class No {
    int elemento;
    No esq, dir;
}
