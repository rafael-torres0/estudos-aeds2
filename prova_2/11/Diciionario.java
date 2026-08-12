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

    public void inserir(String palavra) {
        No letraNo = caminhar(raiz, palavra.charAt(0));
        boolean acabou = false;
        Celula nova = new Celula();
        nova.palavra = palavra;

        if (letraNo.primeiro == null) {
            letraNo.primeiro = nova;
            letraNo.ultimo = nova;
            nova.prox = null;
            
            acabou = true;
        }

        Celula i = letraNo.primeiro;
        if (palavra.compareTo(i.palavra) < 0) {
            nova.prox = i;
            letraNo.primeiro = nova;
            letraNo.ultimo = nova;
            acabou = true;
        }
        else if(i.prox == null){
            i.prox = nova;
            nova.prox = null;
            letraNo.ultimo = nova;
            acabou = true;
        }

        while (!acabou) {
            Celula j = i.prox;
            if (palavra.compareTo(j.palavra) > 0) {
                j = j.prox;
                i = i.prox;
                if(j == null){
                    i.prox = nova;
                    nova.prox = null;
                    letraNo.ultimo = nova;
                    acabou = true;
                }
            } else if (palavra.compareTo(j.palavra) < 0) {
                nova.prox = j;
                i.prox = nova;
                acabou = true;
            } else if(palavra.compareTo(j.palavra) == 0){
                acabou = true;
            }
        }
    }

    public No caminhar(No i, char letra) {
        if (i == null) {
            i = new No();
            i.letra = letra;
            i.esq = i.dir = null;
            return i;
        } else if (i.letra == letra) {
            return i;
        } else if (letra < i.letra) {
            i = caminhar(i.esq, letra);
        } else if (letra > i.letra) {
            i = caminhar(i.dir, letra);
        }

        return i;
    }
}