public class EstruturaCondicional {
    public static void main(String[] args) {
        int numero = 25;

        // estrutura simples 
        if(numero > 0) {
            System.out.println("É positivo! ");
        }

        //estrutura composta 
        if(numero > 0){
            System.out.println("É positivo!");
        }else{
            System.out.println("É negativo");
        }


        //estrutura aninhada
             if(numero > 0){
            System.out.println("É positivo!");
        }else if(numero < 0 ){
            System.out.println("É negativo");
        }else {
            System.out.println("É nulo");
        }

    }
}
