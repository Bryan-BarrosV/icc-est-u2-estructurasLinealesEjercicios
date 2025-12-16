from sign_validator import SignValidator
from stack_sorter import StackSorter
from queue_utils import QueueUtils


def run_sign_validator():
    print("---SignValidator PYTHON---")
    validator = SignValidator()
    cadena1 = "{[()]}"   # VALIDO
    cadena2 = "{[(])}"   # NO VALIDO
    print(f"Cadena: {cadena1} ¿es válida? {validator.is_valid(cadena1)}")
    print(f"Cadena: {cadena2} ¿es válida? {validator.is_valid(cadena2)}")

def run_stack_sort():
    print("----Ordenar Stack PYTHON----")
    stack = []
    stack.append(5)
    stack.append(1)
    stack.append(4)
    stack.append(2)

    print("Stack original:")
    imprimir_desde_tope(stack)
    StackSorter.ordenar_stack(stack)
    print("Stack ordenado:")
    imprimir_desde_tope(stack)


def imprimir_desde_tope(stack):
    aux = []
    print("(tope) ", end="")

    while len(stack) != 0:
        temp = stack.pop()
        print(temp, end="")
        if len(stack) != 0:
            print(" -> ", end="")
        aux.append(temp)

    while len(aux) != 0:
        stack.append(aux.pop())

    print()

def run_palindrome():
    print("--- Palindromo PYTHON---")
    print("ana es palindromo? ", QueueUtils.es_palindromo("ana"))
    print("radar es palindromo? ", QueueUtils.es_palindromo("radar"))
    print("java es palindromo? ", QueueUtils.es_palindromo("java"))

if __name__ == "__main__":
    run_sign_validator()
    run_stack_sort()
    run_palindrome()
