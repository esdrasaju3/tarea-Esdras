import java.util.TreeSet;
import java.util.TreeMap;

class tree {
    public static void main(String[] args) {
        TreeSet<Integer> numeros = new TreeSet<>();
        numeros.add(50);
        numeros.add(20);
        numeros.add(10);
        System.out.println("Arbol ordenado: " + numeros);

        TreeMap<String, Integer> edades = new TreeMap<>();
        edades.put("Ana ", 30);
        edades.put("Luis ", 25);
        edades.put("Pedro ", 28);
        System.out.println("Arbol ordenado: " + edades);
    }
}

