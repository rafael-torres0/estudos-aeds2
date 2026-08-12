import java.util.Scanner;

public class FilaCirc{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);


        sc.close();
    }
}

class Fila {
    private char[] array;
    private int primeiro;
    private int ultimo;

    public Fila(int capacidade){
        array = new char[capacidade];
        primeiro = ultimo = 0;
    }

    public boolean isPalindromo(){
        boolean eh = true;
        int tamReal = (ultimo + array.length - primeiro) % array.length;
        
        for(int inicio = primeiro, fim = ultimo, i = 0; i < tamReal/2 && eh == true; inicio = (inicio+1) % array.length, fim = ((fim + array.length)- 1) % array.length, i++){
            if(array[inicio] != array[fim])
                eh = false;
        }

        return eh;
    }
}