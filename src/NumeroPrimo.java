
public class NumeroPrimo {
    public static void main(String[] args) {
        int numero = 97;
        System.out.println(esPrimo(numero) ? "Es primo" : "No es primo");

    }

    public static boolean esPrimo(int n){
        if (n<=1){
            return false;
        }
        if (n == 2) {
            return false;
        }
        if (n % 2 == 0){
            return false;
        }
        for (int i = 3; i <=Math.sqrt(n);i +=2){
            if (n%i == 0){
                return false;
            }
        }
        return true;
    }
}
