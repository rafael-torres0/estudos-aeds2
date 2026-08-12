package ArvoreTrieLista;

class Celula {
    public char elemento;
    public Celula prox;
    public No no;
    
    public Celula() {
        this.elemento = 0;
        this.prox = null;
        this.no = null;
    }

    public Celula(char elemento) {
        this.elemento = elemento;
        this.prox = null;
        this.no = new No(elemento);
    }
}
