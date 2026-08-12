public class Arvore {
    private No raiz;

    public boolean isAVL() {
        int min = Integer.MIN_VALUE;
        int max = Integer.MAX_VALUE;
        return isAVL(raiz, min, max);
    }

    public boolean isAVL(No no, int min, int max) {
        //se a raiz for nula, então ela é balanceada e de busca, já que não tem nada para desbalancea-la
        boolean resp = true;

        if(no != null) {        
        if(no.elemento < min || no.elemento > max) {return false;}
        else {
            resp = isAVL(no.esq, min, no.elemento);//desce para a esquerda
            if(resp) resp = isAVL(no.dir, no.elemento, max); //se resp for false nem entra na próxima recurssão / desce para a direita

            if(resp){ //verificar se é avl agora
                int fator = calcAltura(no.dir) - calcAltura(no.esq);
                if(Math.abs(fator) > 1) return false;
            } 
            }
        }
        
        return resp;
    }

    public int calcAltura(No no) {
        if(no == null) return 0;
        return Math.max(calcAltura(no.esq), calcAltura(no.dir)) + 1;
    }
}

class No {
    public int elemento;
    public No esq, dir;
}