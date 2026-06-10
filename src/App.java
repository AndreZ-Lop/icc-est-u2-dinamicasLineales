import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
public class App {
    public static void main(String[] args) throws Exception {
        runLinkedList(); 
        runQueue(); 
        runStack(); 
        System.out.println(Ejercicio1.invertString("COMPUTACION"));
        System.out.println(Ejercicio2.esPalindromo("OSO"));
    }

    private static void runStack() {
        System.out.println("Pilas");
        Stack<String> pila = new Stack<>();
        pila.push("A");
        pila.push("B");
        pila.push("C");
        String elemento = pila.pop();
        pila.size();
        System.out.println(elemento);

        Deque<String> pilaEspecial = new ArrayDeque<>(); //guarda en arreglo
        Deque<String> pilaEspecial2 = new LinkedList<>(); // guarda en nodos
        pilaEspecial.push("a");
        pilaEspecial2.push("A");
        pilaEspecial.pop();
        pilaEspecial2.pop(); 
    }

    private static void runQueue() {
        System.out.println("Colas");
        Queue<String> cola = new ArrayDeque<>();
        cola.offer("Jose");
        cola.offer("Andres");
        cola.offer("Ana");

        System.out.println("Esta vacio: " + cola.isEmpty());
        System.out.println(cola.size());

        System.out.println(cola.peek());
        System.out.println(cola.size());

        System.out.println(cola.poll());
        System.out.println(cola.size());

        while(!cola.isEmpty()){
            String cliente = cola.poll();
            System.out.println("Atendi a: " + cliente);

        }
        // offer -> agrega a final
        // peek -> devuelve el primero sin eliminar
        // poll -> devuelve el primero, lo eliminar y lo retorna


    }

    private static void runLinkedList() {
        System.out.println("Lista Enlazada / LinkedList");
        LinkedList<String> nombres = new LinkedList<>();
        System.out.println("Esta vacia: " + nombres.isEmpty());
        System.out.println("Tamanio: " + nombres.size());
        nombres.add("Juan");
        nombres.add("Pedro");
        nombres.add("Maria");
        nombres.add("Diego");

        System.out.println("Esta vacia: " + nombres.isEmpty());
        System.out.println("Tamanio: " + nombres.size());

        System.out.println(nombres.getFirst());
        System.out.println(nombres.get(2));
        System.out.println(nombres.getLast());

        System.out.println(nombres.pop());
        System.out.println(nombres.size());


    }
}
