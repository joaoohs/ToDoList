import java.util.Scanner;
import java.util.ArrayList;

public class ToDoListApp {
    private static ArrayList<Tarefa> tarefas = new ArrayList<>();
    private static int contadorId = 1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean rodando = true;

        while (rodando) {
            System.out.println("\n--- ToDoList ---");
            System.out.println("1. Criar tarefa");
            System.out.println("2. Listar tarefas");
            System.out.println("3. Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = scanner.nextInt();
            scanner.nextLine();  // Consumir a linha

            switch (opcao) {
                case 1:
                    System.out.print("Título: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Descrição: ");
                    String descricao = scanner.nextLine();
                    Tarefa novaTarefa = new Tarefa(contadorId++, titulo, descricao);
                    tarefas.add(novaTarefa);
                    System.out.println("Tarefa criada!");
                    break;
                case 2:
                    System.out.println("\nLista de Tarefas:");
                    for (Tarefa t : tarefas) {
                        System.out.println(t);
                    }
                    break;
                case 3:
                    rodando = false;
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }

        scanner.close();
    }
}
