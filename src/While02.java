public class While02 {
    public static void main(String[] args) {
        // Lendo array com While

         String [] tarefas = {
            "Jogar no Pc",
            "Fazer rapel",
            "Jogar bola",
            "Comer"
        };

        int c = 0; 

        while (c < tarefas.length) {
            System.out.println("Elemento na posição: " + c + ":" + tarefas[c]);
            c++;
        }
        
    }
}
