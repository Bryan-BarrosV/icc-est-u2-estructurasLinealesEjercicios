package utils;

import java.util.Stack;

public class StackSorter {

    public static void ordenarStack(Stack<Integer> stack) {
        Stack<Integer> aux = new Stack<>();
        while (!stack.isEmpty()) {
            int temp = stack.pop();
            while (!aux.isEmpty() && aux.peek() > temp) {
                stack.push(aux.pop());
            }
            aux.push(temp);
        }
        while (!aux.isEmpty()) {
            stack.push(aux.pop());
        }
    }
}
