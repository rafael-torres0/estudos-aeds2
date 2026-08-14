import java.util.Scanner;

public class SelectionSort {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] vet = new int[n];

        for (int i = 0; i < n; i++) {
            vet[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            System.out.print(vet[i] + " ");
        }
        System.out.println();

        selectionSort(vet, n);

        for (int i = 0; i < n; i++) {
            System.out.print(vet[i] + " ");
        }
        System.out.println();

        sc.close();
    }

    public static void selectionSort(int[] vet, int n){
        for(int i = 0; i < n - 1; i++){
            int menor = i;
            for(int j = i + 1; j < n; j++){
                if(vet[j] < vet[menor]){
                    menor = j;
                }
            }
            swap(i, menor, vet);
        }
    }

    public static void swap(int i, int j, int[] vet){
        int tmp = vet[i];
        vet[i] = vet[j];
        vet[j] = tmp;
    }
}
