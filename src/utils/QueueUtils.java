package utils;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class QueueUtils {

    public static boolean esPalindromo(String texto) {

        Queue<Character> original = new LinkedList<>();
        Queue<Character> invertida = new LinkedList<>();
        Queue<Character> auxiliar = new LinkedList<>();
        Stack<Character> pila = new Stack<>();

        for (char character : texto.toCharArray()) {
            original.add(character);
            auxiliar.add(character);
        }

        while (!auxiliar.isEmpty()) {
            pila.push(auxiliar.poll());
        }

        while (!pila.isEmpty()) {
            invertida.add(pila.pop());
        }

        while (!original.isEmpty()) {
            if (!original.poll().equals(invertida.poll())) {
                return false;
            }
        }

        return true;
    }
}
