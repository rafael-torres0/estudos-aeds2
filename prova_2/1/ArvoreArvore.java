public class ArvoreArvore {
    No raiz;

    public int contarPalavras(char primeiro, char ultimo) {
        int contador = 0;
        No prim = acharPrimeiro(primeiro, raiz);
        
        if(prim != null){
            contador = contar(prim.raiz, ultimo, 0); 
        }

        return contador;
    }

    public No acharPrimeiro(char primeiro, No i) {
        if (i != null) {
            if (i.letra == primeiro) {
                return i;

            } else if (primeiro > i.letra) {
                i = acharPrimeiro(primeiro, i.dir);

            } else if (primeiro < i.letra) {
                i = acharPrimeiro(primeiro, i.esq);
            }
        }
        return i;
    }

    public int contar(No2 i, char ult, int c){
        if(i != null){
            if(i.palavra.charAt(i.palavra.length()-1) == ult)
                c++;
            c = contar(i.esq, ult, c);
            c = contar(i.dir, ult, c);
        }
        return c;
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