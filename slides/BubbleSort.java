import java.util.Scanner;

public class BubbleSort {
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

        bubbleSort(vet, n);

        for (int i = 0; i < n; i++) {
            System.out.print(vet[i] + " ");
        }
        System.out.println();

        sc.close();
    }

    public static void bubbleSort(int[] vet, int n) {
        for (int i = 0; i < n - 2; i++) {
            for (int j = n - 1; j > i; j--) {
                if (vet[j] < vet[j - 1]) {
                    swap(j, j - 1, vet);
                }
            }
        }
    }

    public static void swap(int i, int j, int[] vet) {
        int tmp = vet[i];
        vet[i] = vet[j];
        vet[j] = tmp;
    }
}
