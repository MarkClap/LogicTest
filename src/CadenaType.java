public class CadenaType {
    public static void main(String[] args) {
        String cadena = "hola";
        int count = 0;
        for (int index = 0; index<cadena.length(); index++){
            if (cadena.charAt(index) == 'a' || cadena.charAt(index) == 'e' || cadena.charAt(index) == 'i' || cadena.charAt(index) == 'o' || cadena.charAt(index) == 'u') {
                count++;
            }
        }
        boolean respuesta = false;
        StringBuilder cadenareverse = new StringBuilder(cadena).reverse();
        if (cadena.equalsIgnoreCase(String.valueOf(cadenareverse))) {
            respuesta = true;
            System.out.println("Es palindromo: " + respuesta);
        } else {
            System.out.println("Es palindromo: " + respuesta);
        }
        System.out.println(count);
    }
}
