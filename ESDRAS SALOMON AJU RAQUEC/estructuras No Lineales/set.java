import java.util.Set;
import java.util.HashSet;
import java.util.TreeSet;

public class set {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        set.add("A"); // agregar
        set.add("B");
        set.add("C");
        set.add("A"); // no entra (duplicado)

        System.out.println("HashSet: " + set);
        set.remove("B"); // eliminar
        System.out.println("Contiene A? " + set.contains("A")); // buscar

        for (String elem : set) { // recorrer
            System.out.println("Elemento: " + elem);
        }

        TreeSet<Integer> treeSet = new TreeSet<>();
        treeSet.add(30);
        treeSet.add(10);
        treeSet.add(20);
        System.out.println("TreeSet ordenado: " + treeSet);
    }
}
