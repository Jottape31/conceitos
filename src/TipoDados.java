public class TipoDados {
    public static void main(String[] args) {
        // tipo primitivo
        byte numero = 8;  // tipo byte: armazena até 8 bits
        int idade = 25;  // tipo int: armazena dados inteiros
        double altura = 1.69; // tipo double: armazena numeros do tipo ponto flutuante 
        float peso = 75.5f; // tipo float: armazena ///// com precisão simples
        boolean ativo = true; // tipo boleano: true ou  false
        char inicial = 'J'; // tipo de dado caractere: armazena apenas 1 caracter

        //  Classes wrapper
        // Byte numeroWrapper = numero; // tipo Byte
        // Integer idadeWraper = idade; // tipo inteiro
        // Double alturawrapper = altura; // tipo ponto flutuante 
        // Float pesoWrapper = peso;  // tipo ponto flutuante simples
        // Boolean ativoWrapper = ativo; // tipo boleano

        String nome = "João"; // tipo String = armazema uma cadeia 

        // Saída
        System.out.println(numero);
        System.out.println(idade);
        System.out.println(altura);
        System.out.println(peso);
        System.out.println(ativo);
        System.out.println(inicial);
        System.out.println(nome);
    }
}
