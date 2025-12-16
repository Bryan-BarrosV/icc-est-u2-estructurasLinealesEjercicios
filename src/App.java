import java.util.Stack;

import utils.QueueUtils;
import utils.SignValidator;
import utils.StackSorter;

public class App {

    public static void main(String[] args) {
        runSignValidator();
        runStackSort();
        runPalindrome();
    }

    private static void runSignValidator() {
        SignValidator signValidator = new SignValidator();

        String cadena1 = "{[()]}"; // VALIDO
        String cadena2 = "{[(])}"; // NO VALIDO

        System.out.println("Cadena: " + cadena1 + " es valida? " + signValidator.isValid(cadena1));
        System.out.println("Cadena: " + cadena2 + " es valida? " + signValidator.isValid(cadena2));
    }

    private static void runStackSort() {
        Stack<Integer> stack = new Stack<>();

        stack.push(5);
        stack.push(1);
        stack.push(4);
        stack.push(2);

        System.out.println("Stack original:");
        imprimirDesdeTope(stack);
        StackSorter.ordenarStack(stack);
        System.out.println("Stack ordenado:");
        imprimirDesdeTope(stack);

    }

    private static void imprimirDesdeTope(Stack<Integer> stack) {
        Stack<Integer> aux = new Stack<>();
        System.out.print("(tope) ");

        while (!stack.isEmpty()) {
            int temp = stack.pop();
            System.out.print(temp);
            if (!stack.isEmpty()) {
                System.out.print(" -> ");
            }

            aux.push(temp);

        }
        while (!aux.isEmpty()) {
            stack.push(aux.pop());
        }

        System.out.println();
    }

    private static void runPalindrome() {
        System.out.println("ana es palindromo? " + QueueUtils.esPalindromo("ana"));
        System.out.println("radar es palindromo? " + QueueUtils.esPalindromo("radar"));
        System.out.println("java es palindromo? " + QueueUtils.esPalindromo("java"));
    }

}
