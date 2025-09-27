import java.util.*;

public class graph {
    public static void main(String[] args) {
        Map<String, List<String>> grafo = new HashMap<>();
        grafo.put("A", new ArrayList<>(Arrays.asList("B", "C")));
        grafo.put("B", new ArrayList<>(Arrays.asList("A", "D")));
        grafo.put("C", new ArrayList<>(Arrays.asList("A", "D")));
        grafo.put("D", new ArrayList<>(Arrays.asList("B", "C")));

        System.out.println("Vecinos de A: " + grafo.get("A")); // buscar
        grafo.get("A").add("D"); // agregar conexión
        grafo.get("A").remove("C"); // eliminar conexión

        for (String nodo : grafo.keySet()) { // recorrer
            System.out.println(nodo + " → " + grafo.get(nodo));
        }
    }
}
