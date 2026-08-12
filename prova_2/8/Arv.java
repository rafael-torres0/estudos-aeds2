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
        if(a == null && b == null){
            return true;
        }
        else if(a == null || b == null){
            return false;
        }

        if(a.elemento != b.elemento){
            return false;
        }

        boolean arvDentro = isEspelho(a.esq, b.dir);
        if(arvDentro == false){
            return false;
        }

        boolean arvFora = isEspelho(a.dir, b.esq);
        if(arvFora == false){
            return false;
        }
        
        return true;
    }
}