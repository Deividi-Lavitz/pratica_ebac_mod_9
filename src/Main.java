public class Main {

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
        fazerTabuada(5);

    }
}
