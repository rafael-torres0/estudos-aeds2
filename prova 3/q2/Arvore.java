package q2;

public class Arvore {
    private No raiz;

    public int contarNosNaoBalanceados() {
        int c = 0;
        return contarNosNaoBalanceados(raiz, c);
    }

    public int contarNosNaoBalanceados(No no, int c) {
        if(no == null) return c;
        else {
            c = contarNosNaoBalanceados(no.esq, c);
            c = contarNosNaoBalanceados(no.dir, c);
            int fator = calcAltura(no.dir) - calcAltura(no.esq);

            if(Math.abs(fator) > 1) return ++c;
            else return c; 
        }
    }

    public int calcAltura(No no) {
        if(no == null) return 0;
        else {
            return Math.max(calcAltura(no.esq), calcAltura(no.dir)) + 1;
        }
    }
}

class No {
    public int elemento;
    public No esq, dir;
}
