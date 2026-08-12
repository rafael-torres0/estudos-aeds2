class ArvoreArvore {
    No raiz;

    int contarPalavras(String padrao){
        int tamC = padrao.length();
        No letraNo = acharNo(raiz, padrao.charAt(0));
        int qtd = 0;

        if(letraNo != null){
            No2 raiz2 = letraNo.raiz;
            qtd = contarNo2(raiz2, qtd, tamC);
        }
        return qtd;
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

    public int contarNo2(No2 i, int qtd, int tam){
        if(i != null){
            if(tam == i.palavra.length()){
                qtd++;
            }
            qtd = contarNo2(i.esq, qtd, tam);
            qtd = contarNo2(i.dir, qtd, tam);
        }
        return qtd;
    }
}

class No {
    char letra;
    No esq, dir;
    No2 raiz;
}

class No2 {
    String palavra;
    No2 esq, dir;
}