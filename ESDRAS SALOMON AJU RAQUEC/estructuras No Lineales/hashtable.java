import java.util.Hashtable;
import java.util.Map;

class hashtable {
    public static void main(String[] args) {
        Hashtable<Integer, String> tabla = new Hashtable<>();
        tabla.put(1, "Uno");
        tabla.put(2, "Dos");

        System.out.println("Hashtable: " + tabla);
        System.out.println("Valor de clave 1: " + tabla.get(1));
        tabla.remove(2); // eliminar

        for (Map.Entry<Integer, String> e : tabla.entrySet()) {
            System.out.println(e.getKey() + " → " + e.getValue());
        }
    }
}
