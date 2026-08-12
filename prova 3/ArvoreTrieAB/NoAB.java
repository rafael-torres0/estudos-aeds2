package ArvoreTrieAB;

class NoAB {
    public char elemento;
    public NoAB esq, dir;
    public No no;
    
    public NoAB() {
        this.elemento = 0;
        this.esq = null;
        this.dir = null;
        this.no = null;
    }

    public NoAB(char elemento) {
        this.elemento = elemento;
        this.esq = null;
        this.dir = null;
        this.no = new No(elemento);
    }
}
