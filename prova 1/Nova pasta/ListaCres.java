public class ListaCres {
    int array[];
    int ult;
    int menorP;

    public ListaCres(int tam) {
        array = new int[tam];
        ult = 0;
        menorP = tam;
    }

    public void inserirCres(int x) {
        if (ult == 0) {
            array[ult] = x;
            ult++;
        } else if (x < menorP && x >= ) {
            for (int i = ult - 1; i >= 0; i--) {
                array[i + 1] = array[i];
            }
            array[menorP] = x;
            menorP = x;
            ult++;
        } else if (x < 0) {
            array[ult] = x;
            ult++;
        }
    }
}