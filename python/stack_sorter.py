class StackSorter:

    def ordenar_stack(stack):
        aux = []

        while len(stack) != 0:
            temp = stack.pop()

            while len(aux) != 0 and aux[-1] > temp:
                stack.append(aux.pop())

            aux.append(temp)

        while len(aux) != 0:
            stack.append(aux.pop())
