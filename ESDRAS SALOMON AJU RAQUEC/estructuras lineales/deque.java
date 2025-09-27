import java.util.Deque;
import java.util.ArrayDeque;

public class deque {
    public static void main(String[] args) {
        Deque<Integer> deque = new ArrayDeque<>();

        // Insertar al frente y al final
        deque.addFirst(10);
        deque.addLast(20);

        deque.offerFirst(5);
        deque.offerLast(30);

        // Consultar sin eliminar
        System.out.println("Primero: " + deque.peekFirst()); 
        System.out.println("Último: " + deque.peekLast());   

        // Eliminar
        System.out.println("Eliminado primero: " + deque.pollFirst());
        System.out.println("Eliminado último: " + deque.pollLast());

        // Recorrer el deque
        for (int num : deque) {
            System.out.println(num);
        }
    }
}
 