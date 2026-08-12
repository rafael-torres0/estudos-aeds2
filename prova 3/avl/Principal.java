public class Principal {
    public static void main(String[] args) {
        try{
            AVL avl = new AVL();

            int array[] = {4, 35, 10, 13, 3, 30, 15, 12, 7, 40, 20};
            for(int i = 0; i < array.length; i++) {
                int item = array[i];
                System.out.println("Inserindo -> " + item);
                avl.inserir(item);
                avl.caminharPre();
            }
        } catch (Exception erro) {
            System.out.println(erro.getMessage());
        }
    }
}
