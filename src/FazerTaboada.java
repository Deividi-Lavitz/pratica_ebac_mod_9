import java.util.Scanner;

public class FazerTaboada {

    public static void fazerTabuada(int num){
        int contador = 1;
        int resultado;

        while (contador <= 10) {
            resultado = contador * num;

            System.out.printf("%s x %s = %s\n", contador, num, resultado);

            contador++;
        }
    }


    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String input;
        int numero;

        System.out.println("Olá, digite um número para calcular a tabuada: ");
        input = sc.nextLine().trim();

        numero = Integer.parseInt(input);

        fazerTabuada(numero);

        sc.close();

    }
}
