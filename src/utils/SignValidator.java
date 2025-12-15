package utils;

import java.util.Stack;

public class SignValidator {
    // Idenficar si es de apertura o si es de cierre
    // Validar contra la pila
    public boolean isValid(String signos) {
        Stack<Character> stack = new Stack<>();

        char[] caracteres = signos.toCharArray();
        for (Character character : caracteres) { // convierte a mi cadena en un arrgelo de caracteres
            // boolean isApertura = getIsApertura(character);
            if (getIsApertura(character)) {
                stack.push(character);
            }else{
                if(stack.isEmpty()){
                    return false;
                }
                char ultimo = stack.pop();

                if (!isTipoIgual(ultimo, character)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    private boolean getIsApertura(char c) {
        return (c == '(' || c == '[' || c == '{');
    }
    private boolean isTipoIgual(char apertura, char cierre ){
    return (apertura == '(' && cierre == ')') ||(apertura == '[' && cierre == ']') ||(apertura == '{' && cierre == '}');
}

}