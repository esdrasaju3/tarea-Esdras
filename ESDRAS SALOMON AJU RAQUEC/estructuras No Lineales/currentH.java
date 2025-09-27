import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class currentH {
    public static void main(String[] args) {
        ConcurrentHashMap<String, Integer> mapa = new ConcurrentHashMap<>(); // Crear un Concurrent HashMap

        mapa.put("A", 10); // Agregar elementos (put)
        mapa.put("B", 20);
        mapa.put("C", 30);

        System.out.println("Mapa actual: " + mapa); // Muestra contenido

        // 4. Buscar un valor con una clave (get)
        System.out.println("Valor de la clave 'B': " + mapa.get("B"));

        // 5. Verificar si contiene una clave o valor
        System.out.println("¿Contiene clave 'A'? " + mapa.containsKey("A"));
        System.out.println("¿Contiene valor 30? " + mapa.containsValue(30));

        // 6. Eliminar por clave
        mapa.remove("C");
        System.out.println("Después de eliminar 'C': " + mapa);

        // 7. Reemplazar un valor existente
        mapa.replace("B", 25);
        System.out.println("Después de reemplazar 'B': " + mapa);

        // 8. Operaciones atómicas (muy útiles en concurrencia)
        mapa.putIfAbsent("D", 40); // agrega solo si no existe
        mapa.compute("A", (k, v) -> v + 5); // suma 5 al valor de A
        System.out.println("Después de operaciones atómicas: " + mapa);

        // 9. Recorrer con forEach (seguro en concurrencia)
        System.out.println("Recorriendo el mapa:");
        mapa.forEach((clave, valor) -> System.out.println(clave + " → " + valor));
    }
}
