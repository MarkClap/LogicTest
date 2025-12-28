public class NumberType {
    public static void main(String[] args) {
        int number = 0;

        if (number % 2 == 0){
            System.out.println("es par");
        } else {
            System.out.println("es impar");
        }

        if (number == 0){
            System.out.println("es 0");
        } else if (number>0){
            System.out.println("positivo");
        } else {
            System.out.println("negativo");
        }
    }
}
