import java.util.Scanner;

public class App {
    public static boolean ehPar(int numero){
        if(numero % 2 == 0){
            return true;
        } else {
            return false;
        }
    }

     public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in);

        System.out.println("Digite um número: ");
        int numero = entrada.nextInt();

        if(ehPar(numero)){
            System.out.println("O número é par.");
        } else {
            System.out.println("O número é impar.");
        }

        entrada.close();
    }
}
