import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        ArrayQueue<Job> queue = new ArrayQueue<>();
        ArrayStack<Job> stack = new ArrayStack<>();
        SinglyLinkedList<Job> log = new SinglyLinkedList<>();

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line;
        boolean running = true;

        while (running && (line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;

            String[] parts = line.trim().split("\s+", 2);
            String cmd = parts[0].toUpperCase();

            switch (cmd) {
                case "ADD": {
                    if (parts.length < 2 || parts[1].trim().isEmpty()) {
                        System.out.println("Falta ID de trabajo");
                    } else {
                        String id = parts[1].trim();
                        queue.enqueue(new Job(id));
                    }
                    break;
                }
                case "PROCESS": {
                    if (parts.length < 2) {
                        System.out.println("Número inválido para PROCESS");
                        break;
                    }
                    try {
                        int n = Integer.parseInt(parts[1].trim());
                        int toDo = Math.min(n, queue.size());
                        for (int i = 0; i < toDo; i++) {
                            Job j = queue.dequeue();
                            if (j != null) stack.push(j);
                        }
                    } catch (Exception e) {
                        System.out.println("Número inválido para PROCESS");
                    }
                    break;
                }
                case "COMMIT": {
                    while (!stack.isEmpty()) {
                        Job j = stack.pop();
                        log.addLast(j);
                    }
                    break;
                }
                case "ROLLBACK": {
                    if (parts.length < 2) {
                        System.out.println("Número inválido para ROLLBACK");
                        break;
                    }
                    try {
                        int m = Integer.parseInt(parts[1].trim());
                        int toRevert = Math.min(m, log.size());
                        for (int i = 0; i < toRevert; i++) {
                            Job removed = log.removeLast();
                            if (removed != null) queue.enqueueFront(removed);
                        }
                    } catch (Exception e) {
                        System.out.println("Número inválido para ROLLBACK");
                    }
                    break;
                }
                case "PRINT": {
                    printState(queue, stack, log);
                    break;
                }
                case "END": {
                    System.out.println("=== ESTADO FINAL ===");
                    printState(queue, stack, log);
                    running = false;
                    break;
                }
                default:
                    System.out.println("Comando desconocido: " + cmd);
            }
        }
    }

    private static void printState(ArrayQueue<Job> q, ArrayStack<Job> s, SinglyLinkedList<Job> l) {
        System.out.println("QUEUE (pendientes): " + q);
        System.out.println("STACK (procesando): " + s);
        System.out.println("BITÁCORA (confirmados): " + l);
    }
}
