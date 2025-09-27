import java.util.PriorityQueue;

public class priorityQueue {
    public static void main(String[] args) {
        PriorityQueue<Integer> cola = new PriorityQueue<>();
        cola.add(50);
        cola.add(10);
        cola.add(30);

        System.out.println("Cola con prioridad: " + cola);
        System.out.println("poll(): " + cola.poll()); // saca el menor
        System.out.println("peek(): " + cola.peek()); // ver siguiente
        System.out.println("Contiene 30? " + cola.contains(30));

        for (Integer num : cola) {
            System.out.println("Elemento: " + num);
        }
    }
}
