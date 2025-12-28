import java.util.*;

public class ListaRepetidosSort {
    public static void main(String[] args) {

        List<String> nombres = Arrays.asList(
                "Ana", "Luis", "Maria", "Pedro", "Ana",
                "Juan", "Maria", "Elena", "Luis", "Ana", "Pedro"
        );

        Map<String, Integer> contador = new HashMap<>();

        for (String nombre : nombres) {
            contador.put(nombre, contador.getOrDefault(nombre, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : contador.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
