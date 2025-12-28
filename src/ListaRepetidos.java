import java.util.*;

public class ListaRepetidos {
    public static void main(String[] args) {
        List<String> nombres = new ArrayList<>(Arrays.asList("Ana", "Luis", "Maria", "Pedro", "Ana",
                "Juan", "Maria", "Elena", "Luis", "Ana", "Pedro"));
        HashMap<String,Integer> resultado = new HashMap<>();
        Collections.sort(nombres);
        int count = 1;
        for (int i = 1; i< nombres.size();i++){
            if (Objects.equals(nombres.get(i - 1), nombres.get(i))){
                count++;
                continue;
            }
//            System.out.println(nombres.get(i-1) + " -> " + count);
            resultado.put(nombres.get(i-1),count);
            count = 1;
        }
//        System.out.println(nombres.get(nombres.size()-1) + " -> " + count);
        resultado.put(nombres.get(nombres.size()-1),count);

        for (Map.Entry<String, Integer> n : resultado.entrySet()) {
            System.out.println(n.getKey() + " -> " + n.getValue());
        }
    }
}
