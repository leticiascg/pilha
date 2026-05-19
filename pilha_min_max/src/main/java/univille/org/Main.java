package univille.org;

/**
 * Demonstração da MinMaxStack.
 * Exibe min() e max() após cada operação de push e pop.
 */
public class Main {

    private static void printEstado(String operacao, MinMaxStack<Integer> pilha) {
        if (pilha.isEmpty()) {
            System.out.printf("%-26s | Pilha: %-32s | min: %-5s | max: %-5s%n",
                    operacao, "[]", "-", "-");
        } else {
            System.out.printf("%-26s | Pilha: %-32s | min: %-5d | max: %-5d%n",
                    operacao,
                    pilha.toString(),
                    pilha.min(),
                    pilha.max());
        }
    }

    public static void main(String[] args) {

        System.out.println("=".repeat(92));
        System.out.println(" MinMaxStack – Demonstração completa");
        System.out.println("=".repeat(92));
        System.out.printf("%-26s | %-34s | %-7s | %-7s%n",
                "Operação", "Estado da Pilha", "min()", "max()");
        System.out.println("-".repeat(92));

        MinMaxStack<Integer> pilha = new MinMaxStack<>();

        // --- Inserções ---
        pilha.push(5);  printEstado("push(5)",           pilha);
        pilha.push(3);  printEstado("push(3)",           pilha);
        pilha.push(7);  printEstado("push(7)",           pilha);
        pilha.push(2);  printEstado("push(2)",           pilha);
        pilha.push(2);  printEstado("push(2) duplicado", pilha);
        pilha.push(8);  printEstado("push(8)",           pilha);
        pilha.push(1);  printEstado("push(1)",           pilha);

        System.out.println("-".repeat(92));

        // --- Remoções ---
        pilha.pop();    printEstado("pop() → removeu 1", pilha);
        pilha.pop();    printEstado("pop() → removeu 8", pilha);
        pilha.pop();    printEstado("pop() → removeu 2", pilha);
        pilha.pop();    printEstado("pop() → removeu 2", pilha);

        System.out.println("-".repeat(92));

        // --- Novas inserções para testar atualização de max ---
        pilha.push(10); printEstado("push(10)",          pilha);
        pilha.push(0);  printEstado("push(0)",           pilha);

        System.out.println("-".repeat(92));

        // --- Esvaziando ---
        while (!pilha.isEmpty()) {
            int topo = pilha.peek();
            pilha.pop();
            printEstado("pop() → removeu " + topo, pilha);
        }

        System.out.println("=".repeat(92));
        System.out.println("Pilha vazia. Demonstração concluída.");

        // --- Teste de exceção ---
        System.out.println();
        System.out.println("Chamando min() em pilha vazia...");
        try {
            pilha.min();
        } catch (java.util.EmptyStackException e) {
            System.out.println("EmptyStackException capturada: pilha está vazia.");
        }
    }
}
