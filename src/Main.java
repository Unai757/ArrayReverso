import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime la dimension del array");
        int dimension = sc.nextInt();
        int[] numeros = new int[dimension];
        for (int i = 0; i < dimension; i++) {
            System.out.println("Dime el numero " + (i + 1) + ":");
            numeros[i] = sc.nextInt();
        }

        int[] numerosInventidos = new int[dimension];
        for (int i = 0; i < numerosInventidos.length; i++) {
            //Invertimos el array ponemos dimension -1-i para que empiece desde el último y continue dependiendo de la i
             numerosInventidos[i]=numeros[dimension-1-i];
        }

        System.out.println("Array normal");
        for (int patata : numeros) {
            System.out.println(patata);
        }
        System.out.println("Array invertido");
        for (int patata2:numerosInventidos) {
            System.out.println(patata2);
        }
    }
}
