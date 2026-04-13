public class App {
    public static int maiorNumero (int a, int b){
        if(a > b){
            return a;
        } else {
            return b;
        }
    }

    public static void main (String[] args) {
        int resultado = maiorNumero(43, 42);
        System.out.println(resultado);
    }
}

