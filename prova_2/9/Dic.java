class Celula {
    public String palavra;
    public Celula prox;
}

class No {
    public char letra;
    public No esq, dir;
    public Celula primeiro, ultimo;
}

class Dicionario {
    private No raiz;

    public void remover(String palavra) {
        No letraNo = acharNo(raiz, palavra.charAt(0));
        Celula i = letraNo.primeiro;

        //remover no inicio
        if(i != null && i.palavra.equals(palavra)){
            if(i.prox == null){
                letraNo.primeiro = letraNo.ultimo = null;
            }
            else{
                letraNo.primeiro = i.prox;
            }
        }
        else if(i != null){
            Celula j = i.prox;
            while (j != null && palavra.compareTo(j.palavra) <= 0) {
                if(palavra.equals(j.palavra)){
                    
                    //remover no fim
                    if(j.prox == null){
                        letraNo.ultimo = i;
                        i.prox = null;
                        j = null;
                    }
                    else {

                        //remover no meio
                        Celula tmp = j;
                        j = j.prox;
                        i.prox = j;
                        tmp.prox = null;
                    }
                }
                else {
                    j = j.prox;
                    i = i.prox;
                }
            }
        }

    }

    public No acharNo(No i, char letra){
        if(i != null){
            if(letra == i.letra){
                return i;
            }
            else if(letra < i.letra){
                i = acharNo(i.esq, letra);
            }
            else {
                i = acharNo(i.dir, letra);
            }
        }
        return i;
    }
}