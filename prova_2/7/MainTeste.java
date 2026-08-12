public class MainTeste {
    public static int[] vetorOrdenado(int[] vetA, int[] vetB) {
        int m = vetA.length, n = vetB.length;
        int tamC = m + n;
        int[] vetC = new int[tamC];
        int i = 0;

        while (m > 0 || n > 0) {
            if (m > 0) {
                if (vetA[m - 1] < vetB[n - 1]) {
                    if(n > 0){
                        vetC[i] = vetA[m - 1];
                        m--;
                        i++;
                    }
                    else {
                        while (m > 0) {
                            vetC[i] = vetA[m-1];
                            m--;
                            i++;
                        }
                    }
                }
            } else if (n > 0) {
                if (vetA[m - 1] > vetB[n - 1]) {
                    if(m > 0){
                        vetC[i] = vetB[n - 1];
                        n--;
                        i++;
                    }
                    else{
                        while (n > 0) {
                            vetC[i] = vetB[n-1];
                            i++;
                            n--;
                        }
                    }
                }
            }
        }
        return vetC;
    }
}
