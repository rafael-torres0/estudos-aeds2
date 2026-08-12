public class Pilha {
    private char[] array;
    private int topo; // Aponta para a próxima posição livre (onde o próximo item será inserido)

    public Pilha(int capacidade){
        array = new char[capacidade];
        topo = 0;
    }

    // Métodos de inserir (push) e remover (pop) não importam para o exercício

    public void inverter() {
        if(topo != 0){
            for(int inicio = 0,  fim = topo-1; inicio < fim; inicio++, fim--){
                char aux = array[inicio];
                array[inicio] = array[fim];
                array[fim] = aux;
            }
        }
    }
}