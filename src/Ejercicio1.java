import java.util.Stack;

public class Ejercicio1 {
        ///
        /// Metodo que devuelve una cadena 
        /// de texto invertida
        /// texto -> COMPUTACION
        /// return ->NOICATUPMOC
        /// USANDO SOLO PILAS
    public static String invertString(String texto){
        Stack<Character> letras = new Stack<>();
        String palabraInvertida = "";
        texto.toCharArray();
        for( char letra : texto.toCharArray()){
            letras.push(letra);
        }
        while(!letras.isEmpty()){
            palabraInvertida += letras.pop();
        }
        return palabraInvertida;
    }
}
