import java.util.ArrayDeque;
import java.util.Deque;

public class Ejercicio2 {
    public static boolean esPalindromo(String texto){
        Deque<Character> pilaCaracteres = new ArrayDeque<>();
        String palabraInvertida = "";
        for(char letra : texto.toCharArray()){
            pilaCaracteres.push(letra);
        }

        while(!pilaCaracteres.isEmpty()){
            palabraInvertida += pilaCaracteres.pop();
        }
        return palabraInvertida.equals(texto);
    }
}
