public class FilaCircular {
    private char[] array;
    private int primeiro;
    private int ultimo;

    public FilaCircular(int capacidade) {
        array = new char[capacidade];
        primeiro = ultimo = 0;
    }

    // Metodos normais de inserir e remover não importam para o exercício

    public void removerTodas(char alvo) {
        int leitor, escritor;
    for (leitor = primeiro, escritor = primeiro; leitor != ultimo; leitor = (leitor+1) % array.length) {
        if (array[leitor] != alvo) {
            array[escritor] = array[leitor];
            escritor = (escritor+1) % array.length;
        }
    }
    ultimo = escritor;
}
}
