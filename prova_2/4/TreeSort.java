public class TreeSort{
    No raiz;
    int indice = 0;

    public No inserir(No i, int num){
        if(i == null){
            i = new No(num);
        }
        else if(num < i.num){
            i.esq = inserir(i.esq, num);
        }
        else if(num > i.num){
            i.dir = inserir(i.dir, num);
        }
        return i;
    }

    public void emOrdem(No i, int array[]){
        if(i != null){
            emOrdem(i.esq, array);
            array[indice] = i.num;
            indice++;
            emOrdem(i.dir, array);
        }
    }

    public void ordenar(int array[]){
        for(int i = 0; i < array.length;  i++){
            raiz = inserir(raiz, array[i]);
        }

        emOrdem(raiz, array);
    }
}

class No{
    int num;
    No esq, dir;

    public No(int num){
        this.num = num;
        esq = dir = null;
    }
}