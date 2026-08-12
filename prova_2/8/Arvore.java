class No {
    public int elemento;
    public No esq, dir;
}

class Arvore {
    private No raiz;

    public boolean isEspelho(Arvore outra) {
        return isEspelho(this.raiz, outra.raiz);
    }

    private boolean isEspelho(No a, No b) {
        if(a == null && b == null)
            return true;

        if(a == null || b == null)
            return false;

        if(a.elemento != b.elemento)
            return false;

        boolean espelhoFora = isEspelho(a.esq, b.dir);
        if(!espelhoFora)
            return false;

        boolean espelhoDentro = isEspelho(a.dir, b.esq);
        if(!espelhoDentro)
            return false;

        return true;
    }
}