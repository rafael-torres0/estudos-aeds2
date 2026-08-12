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
        Celula j = i.prox;
        boolean acabou = false;

        if (letraNo.primeiro.palavra.equals(palavra)) {
            letraNo.primeiro = letraNo.primeiro.prox;
            acabou = true;
        }

        while (j != null && !acabou) {
            if (j.palavra.equals(palavra) && j.prox != null) {
                j = j.prox;
                i.prox = j;
                acabou = true;
            } else if (j.palavra.equals(palavra) && j.prox == null) {
                letraNo.ultimo = i;
                i.prox = null;
                acabou = true;
            } else if (palavra.compareTo(j.palavra) < 0) {
                acabou = true;
            } else {
                i = i.prox;
                j = j.prox;
            }
        }
    }

    public No acharNo(No i, char letra) {
        if (i != null) {
            if (letra == i.letra) {
                return i;
            } else if (letra < i.letra) {
                i = acharNo(i.esq, letra);
            } else {
                i = acharNo(i.dir, letra);
            }
        }
        return i;
    }
}