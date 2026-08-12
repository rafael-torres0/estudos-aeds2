public class Main {
    public static int[] vetorOrdenado(int[] vetA, int[] vetB) {
        int m = vetA.length;
        int n = vetB.length;
        int tamanho = m + n;
        int[] novoArray = new int[tamanho];
        int i = 0;

        for (; m >= 0 && n >= 0; i++) {
            if (vetA[m] < vetB[n]) {
                novoArray[i] = vetA[m];
                m--;
            } else if (vetB[n] < vetA[m]) {
                novoArray[i] = vetB[n];
                n--;
            }
        }

        // Se o vetA ainda tiver elementos, copia o restante
        while (m >= 0) {
            novoArray[i] = vetA[m];
            m--;
            i++;
        }

        // Se o vetB ainda tiver elementos, copia o restante
        while (n >= 0) {
            novoArray[i] = vetB[n];
            n--;
            i++;
        }

        return novoArray;
    }
}