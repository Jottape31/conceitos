public class Array02 {
    public static void main(String[] args) {
        // Arrays bidimencionais = matrizes
        int [][] matrizNumerica = {
            {1,2,3},
            {4,5,6},
            {7,8,9} // 2x2
        };

        System.out.println("Elemento na posição [0,0]" + matrizNumerica[0][0]);

        // Lendo array com for
        System.out.println("Todos os itens dentro do array: ");
        for(int l = 0; l < matrizNumerica.length; l++){
            for(int c = 0; c < matrizNumerica[l].length; c ++){
                System.out.println(matrizNumerica[l][c] + "");
            }
            System.out.println();
        }
    }
}
