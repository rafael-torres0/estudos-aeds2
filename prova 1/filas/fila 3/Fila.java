public class Fila {
    int[] array;
    int primeiro;
    int ultimo;

    public int removerMaiorQueDez(){
        int removido = -1;
        for(int inicio = primeiro; inicio != ultimo && removido == -1; inicio = (inicio+1) %array.length){
            if(array[inicio] >= 10){
                removido = array[inicio];
                for(int i = inicio; i != ultimo; i = (i+1) %array.length){
                    array[i] = array[(i+1) %array.length];
                }
                ultimo = ((ultimo + array.length)-1) % array.length;
            }
        }

        return removido;
    }
}
