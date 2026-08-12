public class quicSort {
    public void quickSort(int arr[], int inicio, int fim){
        if(inicio < fim){
            int posPivo = particionar(arr, inicio, fim);
            quickSort(arr, inicio, posPivo - 1);
            quickSort(arr, posPivo + 1, fim);
        }
    }

    public int particionar(int arr[], int inicio, int fim){
        int pivo = arr[fim];
        int i = inicio - 1;

        for(int j = inicio; j < fim; j++){
            if(arr[j] <= pivo){
                i++;
                int tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
            }
        }

        int tmp = arr[i + 1];
        arr[i + 1] = arr[fim];
        arr[fim] = tmp;

        return i + 1;
    }
}
