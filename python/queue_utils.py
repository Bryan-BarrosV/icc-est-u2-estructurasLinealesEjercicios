from collections import deque


class QueueUtils:

    def es_palindromo(texto):
        original = deque()
        invertida = deque()
        auxiliar = deque()
        pila = []

        for character in texto:
            original.append(character)
            auxiliar.append(character)

        while len(auxiliar) != 0:
            pila.append(auxiliar.popleft())

        while len(pila) != 0:
            invertida.append(pila.pop())

        while len(original) != 0:
            if original.popleft() != invertida.popleft():
                return False

        return True
