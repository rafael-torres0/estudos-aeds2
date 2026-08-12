

import java.io.EOFException;

public class AVL {
    private No raiz;

    public AVL(){
        raiz = null;
    }

    public boolean pesquisar(int x) {
        return pesquisar(x, raiz);
    }

    private boolean pesquisar(int x, No i) {
		boolean resp;
		if (i == null) {
			resp = false;
		} else if (x == i.elemento) {
			resp = true;
		} else if (x < i.elemento) {
			resp = pesquisar(x, i.esq);
		} else {
			resp = pesquisar(x, i.dir);
		}
		return resp;
	}

    //chamar caminhar em ordem
    public void caminharCentral() {
        System.out.print("[");
        caminharCentral(raiz);
        System.out.println("]");
    }

    //Caminhar em ordem
    private void caminharCentral(No i) {
        if(i != null) {   
            caminharCentral(i.esq);
            System.out.print(i.elemento + " ");
            caminharCentral(i.dir);
        }
    }

    //chamar para Caminhar pre-ordem
    public void caminharPre() {
        System.out.print("[");
        caminharPre(raiz);
        System.out.println("]");
    }

    //Caminhar pre ordem
    private void caminharPre(No i) {
        if(i != null) {
            System.out.print(i.elemento + "(fator) " + (No.getNivel(i.dir) - No.getNivel(i.esq)) + ") ");
            caminharPre(i.esq);
            caminharPre(i.dir);
        }
    }

    //chamar o caminhar por ordem
    public void caminharPos() {
        System.out.print("[ ");
        caminharPos(raiz);
        System.out.println("]");
    }

    //caminhar pos ordem
    private void caminharPos(No i) {
        if(i != null) {
            caminharPos(i.esq);
            caminharPos(i.dir);
            System.out.print(i.elemento + " ");
        }
    }

    public void inserir(int x) throws Exception {
        raiz = inserir(x, raiz);
    }

    private No inserir(int x, No i) throws Exception {
        if(i == null) {
            i = new No(x);
        } else if(x < i.elemento) {
            i.esq = inserir(x, i.esq);
        }else if(x > i.elemento) {
            i.dir = inserir(x, i.dir);
        } else {
            throw new Exception("Erro ao inserir!");
        }
        return balancear(i);
    }

    public void remover(int x) throws Exception {
        raiz = remover(x, raiz);
    }

    private No remover(int x, No i) throws Exception {
        if(i == null) {
            throw new Exception("Erro ao remover!");
        } else if(x < i.elemento) {
            i.esq = remover(x, i.esq);
        } else if(x > i.elemento) {
            i.dir = remover(x, i.dir);

            //se passou daqui, já chegou no elemento certo
        } else if(i.dir == null) {
            i = i.esq;
            //esse de cima vai fazer o filho da esquerda sobrepor o que vai ser removido, já que não tem filho a direita
        } else if(i.esq == null) {
            i = i.dir;

            //esse de cima vai fazer a mesma coisa, mas troca esquerda por direita
        } else {
            i.esq = maiorEsq(i, i.esq);

            //esse de cima vai chamar um método que vai escolher o maior dos filhos à esquerda do nó futuramente removido para sobrepo-lo, já que ele vai
            //ser maior que todos os filhos da esquerda e ser menor que todos of filhos a direita  
        }
        return balancear(i);
    }

    //chamando o nó e seu filho a esquerda
    private No maiorEsq(No i, No j) {
        //achou o maior nó da esquerda do nó pai
        if(j.dir == null) {
            i.elemento = j.elemento; //substitui o pai pelo maior de seus filhos do esq
            j = j.esq;
        } else {
            j.dir = maiorEsq(i, j.dir);
        }
        return j;
    }

    private No balancear(No no) throws Exception {
        if(no != null) {
            int fator = No.getNivel(no.dir) - No.getNivel(no.esq);

            //se balanceada
            if (Math.abs(fator) <= 1) {
                no.setNivel();
                //se desbalanceada para a direita
            } else if (fator == 2) {
                int fatorFilhoDir = No.getNivel(no.dir.dir) - No.getNivel(no.dir.esq);

                if(fatorFilhoDir == -1) {
                    no.dir = rotacionarDir(no.dir);
                }

                no = rotacionarEsq(no);

                //se desbalanceada para a esquerda
            } else if(fator == -2) {
                int fatorFilhoEsq = No.getNivel(no.esq.dir) - No.getNivel(no.esq.esq);

                if(fatorFilhoEsq == 1) {
                    no.esq = rotacionarEsq(no.esq);
                }

                no = rotacionarDir(no);
            } else {
                throw new EOFException(
                    "Erro no No(" + no.elemento + ") com fator de balanceamento (" + fator + ") inválido!");
            }
        }
        return no;
    }

    private No rotacionarDir(No no) {
        System.out.println("Rotacionar Dir(" + no.elemento + ")");
        No noEsq = no.esq;
        No noEsqDir = noEsq.dir;

        noEsq.dir = no;
        no.esq = noEsqDir;

        no.setNivel();
        noEsq.setNivel();
        return noEsq;
    }

    private No rotacionarEsq(No no) {
        System.out.println("Rotacionar ESQ(" + no.elemento + ")");
        No noDir = no.dir;
        No noDirEsq = noDir.esq;

        noDir.esq = no;
        no.dir = noDirEsq;

        no.setNivel();
        noDir.setNivel();
        return noDir;
    }
}