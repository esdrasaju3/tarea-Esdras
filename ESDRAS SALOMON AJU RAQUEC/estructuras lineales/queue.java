import java.util.Queue;
import java.util.LinkedList;

public class queue {
    public static void main(String[] args) {
        Queue<Integer> cola = new LinkedList<>();

        // Agregar elementos
        cola.add(10);      // lanza excepción si no hay espacio
        cola.offer(20);    // devuelve false si no hay espacio

        // Consultar el frente
        System.out.println("Frente: " + cola.peek());  // null si está vacía
        System.out.println("Frente con element: " + cola.element()); // excepción si está vacía

        // Eliminar el frente
        System.out.println("Eliminado: " + cola.poll());   // null si está vacía
        System.out.println("Eliminado con remove: " + cola.remove()); // excepción si está vacía

        // Recorrer la cola
        for (int num : cola) {
            System.out.println(num);
        }
    }
}