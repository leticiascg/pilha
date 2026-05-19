package univille.org;

import java.util.EmptyStackException;
import java.util.Stack;

/**
 * Pilha com operações min() e max() em O(1).
 *
 * mantém duas pilhas auxiliares (minStack e maxStack)
 * que registram, a cada nível, qual é o mínimo e máximo acumulado
 * até aquele ponto. Assim, peek() nessas pilhas sempre devolve o
 * valor correto em O(1), sem varredura.
 *

 */
public class MinMaxStack<T extends Comparable<T>> {

    private final Stack<T> mainStack = new Stack<>();
    private final Stack<T> minStack  = new Stack<>();
    private final Stack<T> maxStack  = new Stack<>();

    // ----------------------------------------------------------------
    // push  –  O(1)
    // ----------------------------------------------------------------
    public void push(T value) {
        mainStack.push(value);

        // minStack: guarda o menor entre o valor inserido e o mínimo atual
        if (minStack.isEmpty() || value.compareTo(minStack.peek()) <= 0) {
            minStack.push(value);
        } else {
            minStack.push(minStack.peek());
        }

        // maxStack: guarda o maior entre o valor inserido e o máximo atual
        if (maxStack.isEmpty() || value.compareTo(maxStack.peek()) >= 0) {
            maxStack.push(value);
        } else {
            maxStack.push(maxStack.peek());
        }
    }

    // ----------------------------------------------------------------
    // pop  –  O(1)
    // ----------------------------------------------------------------
    public T pop() {
        if (isEmpty()) throw new EmptyStackException();
        minStack.pop();
        maxStack.pop();
        return mainStack.pop();
    }

    // ----------------------------------------------------------------
    // peek  –  O(1)
    // ----------------------------------------------------------------
    public T peek() {
        if (isEmpty()) throw new EmptyStackException();
        return mainStack.peek();
    }

    // ----------------------------------------------------------------
    // min  –  O(1)   ← NÃO remove o elemento
    // ----------------------------------------------------------------
    public T min() {
        if (isEmpty()) throw new EmptyStackException();
        return minStack.peek();
    }

    // ----------------------------------------------------------------
    // max  –  O(1)   ← NÃO remove o elemento
    // ----------------------------------------------------------------
    public T max() {
        if (isEmpty()) throw new EmptyStackException();
        return maxStack.peek();
    }

    // ----------------------------------------------------------------
    // utilitários
    // ----------------------------------------------------------------
    public boolean isEmpty() {
        return mainStack.isEmpty();
    }

    public int size() {
        return mainStack.size();
    }

    @Override
    public String toString() {
        return mainStack.toString();
    }
}
