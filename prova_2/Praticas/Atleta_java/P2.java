import java.util.Scanner;

public class P2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Atleta[] atleta = new Atleta[100];
        int c = 0;

        while (sc.hasNext() && c < 100) {
            atleta[c] = new Atleta(sc.next(), sc.nextInt());
            c++;
        }

        int inicio = 0;
        int fim = c-1;

        quickSort(atleta, inicio, fim);

        for (int i = 0; i < c; i++) {
            System.out.println(atleta[i].nome + " " + atleta[i].peso);
        }

        sc.close();
    }

    public static void quickSort(Atleta[] atl, int inicio, int fim){
        if(inicio < fim){
            int posPivo = particionar(atl, inicio, fim);
            quickSort(atl, inicio, posPivo -1);
            quickSort(atl, posPivo +1, fim);
        }
    }

    public static int particionar(Atleta[] atl, int inicio, int fim){
        Atleta pivo = atl[fim];
        int i = inicio -1;
        
        for(int j = inicio; j < fim; j++){
            if(menorQue(atl[j], pivo)){
                i++;
                Atleta tmp = atl[j];
                atl[j] = atl[i];
                atl[i] = tmp;
            }
        }

        Atleta tmp = atl[i+1];
        atl[i+1] = atl[fim];
        atl[fim] = tmp;

        return i+1;
    }

    public static boolean menorQue(Atleta a, Atleta b){
        boolean resp = false;

        if(a.peso != b.peso){
            if(a.peso > b.peso){
                resp = true;
            }
        }
        else {
            if(a.nome.compareTo(b.nome) < 0){
                resp = true;
            }
        }
        return resp;
    }
}

class Atleta{
    int peso;
    String nome;

    public Atleta(String nome, int peso){
        this.peso = peso;
        this.nome = nome;
    }
}