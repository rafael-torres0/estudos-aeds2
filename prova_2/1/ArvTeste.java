    class ArvoreArvore {
        No raiz;

        public int contarPalavras(char primeiro, char ultimo) {
            int qtd = 0;
            No letraNo = acharNo(raiz, primeiro);
            if(letraNo != null){
                qtd = contar(letraNo.raiz, ultimo, qtd);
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
                else{
                    i = acharNo(i.dir, letra);
                }
            }
            return i;
        }

        public int contar(No2 i, char ult, int qtd){
            if(i != null){
                if(ult == i.palavra.charAt(i.palavra.length())){
                    qtd++;
                }
                qtd = contar(i.esq, ult, qtd);
                qtd = contar(i.dir, ult, qtd);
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