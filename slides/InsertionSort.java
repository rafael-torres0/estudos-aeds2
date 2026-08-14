import java.util.Scanner;

public class InsertionSort {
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

        insertionSort(vet, n);

        for (int i = 0; i < n; i++) {
            System.out.print(vet[i] + " ");
        }
        System.out.println();

        sc.close();
    }

    public static void insertionSort(int[] vet, int n) {
        for (int i = 1; i < n; i++) {
            int tmp = vet[i];
            int j = i - 1;

            while (j >= 0 && vet[j] > tmp) {
                vet[j+1] = vet[j];
                j--;
            }
            vet[j + 1] = tmp;
        }
    }
}
