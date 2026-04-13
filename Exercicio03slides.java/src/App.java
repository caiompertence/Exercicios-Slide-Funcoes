import java.util.Scanner;

public class App {
    public static double calculoIMC(double peso, double altura){
        return peso / (altura * altura);
    }

    public static String classificacaoIMC(double imc){
        if (imc < 18.5){
            return "Abaixo do peso";
        }
        if (imc < 25){
            return "Normal";
        }
        if (imc <30){
            return "Sobrepeso";
        } else {
            return "Obesidade";
        }
    }

    public static void main(String[] args) {
        double peso;
        double altura;
        double imc;
        String classificacao;
        Scanner entrada = new Scanner (System.in);

        System.out.println("Digite o peso (em kg): ");
        peso = entrada.nextDouble();
        
        System.out.println("Digite a altura (em metros): ");
        altura = entrada.nextDouble();

        imc = calculoIMC(peso, altura);
        classificacao = classificacaoIMC(imc);

        System.out.println("IMC: " + imc);
        System.out.println("Classificação: " + classificacao);

        entrada.close();
    }
}
