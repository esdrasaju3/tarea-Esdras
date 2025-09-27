import java.util.Stack;
public class stack {
    public static void main(String[] args) {
        //stack pila=new stack(); una forma de crear una pila
        Stack<String> pila = new Stack<>();//de otra forma
        pila.push("1");  
        pila.push("2");
        pila.push("3");
        pila.push("hola como estas");
        System.out.println("Pila: " + pila);
        System.out.println("Elemento en la cima: " + pila.peek());  
        System.out.println("Elemento eliminado: " + pila.pop());  
        System.out.println("Pila después de pop: " + pila);
        System.out.println("¿La pila está vacía? " + pila.empty());
        
        

    }
    
}
