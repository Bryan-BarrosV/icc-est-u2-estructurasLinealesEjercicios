# Práctica: Estructuras de Datos Lineales

>**Nombre:** Bryan Barros       
>**Fecha:** 15 de diciembre de 2025

## Ejercicio 01: Validación de Signos
>Implementar un algoritmo en Java que determine si un String que contiene únicamente los caracteres:
>( ) { } [ ]
>es válido, considerando que:       
>* Todo símbolo de apertura debe cerrarse.
>* Los símbolos deben cerrarse en el orden correcto.
>* Cada símbolo de cierre debe corresponder al tipo.

## Resultados JAVA
![alt text](assets/Res1Java.png)
---
## Resultados PYTHON
![alt text](assets/Res1Python.png)
---

### Funcionamiento del algoritmo

1. Se crea una pila de caracteres.
2. Se recorre la cadena carácter por carácter.
3. Si el carácter es de **apertura** (`(`, `[`, `{`), se inserta en la pila.
4. Si el carácter es de **cierre**:
   - Si la pila está vacía, la cadena es inválida.
   - Se extrae el último símbolo de apertura de la pila.
   - Se verifica que el tipo de apertura coincida con el cierre.
5. Al finalizar el recorrido:
   - Si la pila está vacía, la cadena es válida.
   - Si quedan elementos en la pila, la cadena es inválida.

### Métodos principales

- `isValid(String signos)`  
  Ejecuta la validación completa de la cadena usando la pila.

- `getIsApertura(char c)`  
  Determina si un carácter es un signo de apertura.

- `isTipoIgual(char apertura, char cierre)`  
  Verifica que el par de signos coincida correctamente.



## Ejercicio 02: Ordenar un Stack
>Implementar un algoritmo que ordene un Stack de manera que los elementos más pequeños queden en el tope del Stack.

## Resultados JAVA
![alt text](assets/ResultadoStackJAVA.png)
---
## Resultados PYTHON
![alt text](assets/ResultadoStackPython.png)
---
### Funcionamiento del algoritmo

1. Se crea una pila auxiliar `aux`.
2. Mientras la pila original no esté vacía:
   - Se extrae el elemento del tope (`temp`).
   - Se compara con el tope de la pila auxiliar.
   - Mientras el tope de `aux` sea mayor que `temp`, se regresan esos elementos a la pila original.
   - Se inserta `temp` en la posición correcta dentro de `aux`.
3. Al finalizar, la pila auxiliar queda ordenada.
4. Se pasan nuevamente los elementos de `aux` a la pila original para mantener el resultado final.

### Método principal

- `ordenarStack(Stack<Integer> stack)`  
  Ordena el stack recibido de menor a mayor usando una pila auxiliar.


## Ejercicio 03: Palíndromo usando Colas
>### Idea principal     
>* El método recibe un String   
>* Internamente se usan dos colas
>* No se compara directamente el String
>* Se aprovecha el comportamiento FIFO de las colas

## Resultados JAVA
![alt text](assets/ResultadosPalindormoJAVA.png)
---
## Resultados PYTHON
![alt text](assets/ResultadoPalindromoPython.png)

---
### Funcionamiento del algoritmo

1. Se crean tres colas:
   - `original`: almacena los caracteres del texto en el orden original.
   - `auxiliar`: se usa para copiar los caracteres y prepararlos para la inversión.
   - `invertida`: almacenará los caracteres en orden inverso.
2. Se recorren los caracteres del texto:
   - Cada carácter se inserta en `original` y `auxiliar`.
3. Se vacía la cola `auxiliar` pasando sus elementos a una pila:
   - Esto invierte el orden de los caracteres.
4. Se vacía la pila insertando sus elementos en la cola `invertida`.
5. Se comparan ambas colas (`original` e `invertida`) carácter por carácter:
   - Si alguno no coincide, el texto no es palíndromo.
6. Si todos los caracteres coinciden, el método retorna `true`.

### Método principal

- `esPalindromo(String texto)`  
  Devuelve `true` si la cadena es un palíndromo y `false` en caso contrario.

