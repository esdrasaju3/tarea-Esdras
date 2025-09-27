import java.util.HashMap;
import java.util.TreeMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class map {
    public static void main(String[] args) {
        Map<Integer, String> mapa = new HashMap<>();
        mapa.put(1, "Uno");
        mapa.put(2, "Dos");
        mapa.put(3, "Tres");

        System.out.println("Hash Map: " + mapa);
        System.out.println("Valor de 2: " + mapa.get(2)); // buscar
        mapa.remove(1); // eliminar
        System.out.println("Contiene clave 3? " + mapa.containsKey(3));

        for (Map.Entry<Integer, String> entrada : mapa.entrySet()) {
            System.out.println(entrada.getKey() + " → " + entrada.getValue());
        }

        TreeMap<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("Ana", 30);
        treeMap.put("Luis", 25);
        treeMap.put("Pedro", 28);
        System.out.println("TreeMap ordenado: " + treeMap);

        LinkedHashMap<String, String> linkedMap = new LinkedHashMap<>();
        linkedMap.put("X", "Letra X");
        linkedMap.put("Y", "Letra Y");
        linkedMap.put("Z", "Letra Z");
        System.out.println("LinkedHashMap (orden de inserción): " + linkedMap);
    }
}

