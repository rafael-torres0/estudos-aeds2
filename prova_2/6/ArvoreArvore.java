class ArvoreArvore {
    No raiz;

    public int contarPalavras(String padrao){
        int quantidade = 0;
        int tamanho = padrao.length();
        No noLetra = acharNo(raiz, padrao.charAt(0));
        quantidade = caminharArv(noLetra.raiz, tamanho, 0);

        return quantidade;
    }

    public No acharNo(No i, char letra){
        if(i != null){
            if(letra == i.letra){
                return i;
            }
            else if(letra < i.letra){
                i = acharNo(i.esq, letra);
            }
            else if(letra > i.letra){
                i = acharNo(i.dir, letra);
            }
        }
        return i;
    }

    public int caminharArv(No2 i, int tam, int qtd){
        if(i != null){
            qtd = caminharArv(i.esq, tam, qtd);
            if(i.palavra.length() == tam){
                qtd++;
            }
            qtd = caminharArv(i.dir, tam, qtd);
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