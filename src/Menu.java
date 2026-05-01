import java.util.Scanner;

public class Menu {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String input;
        int number;

        do {
            System.out.println("Escolha a opção desejada: ");
            System.out.println("1 - Continuar");
            System.out.println("2 - Sair");

            input = sc.nextLine().trim();
            number = Integer.parseInt(input);

            if (number == 2){
                break;
            }

            System.out.println("Escreva uma palavra ou frase: ");
            input = sc.nextLine().trim();

            System.out.println(input);

        } while (number == 1);

        System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");

        sc.close();
    }
}
