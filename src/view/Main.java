package view;

import controller.TarefaController;
import model.Tarefa;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static void printLista(ArrayList<Tarefa> lista) {
        for (Tarefa t : lista) {
            System.out.println("----------------------------");
            System.out.println("Nome: " + t.getName());
            System.out.println("Desc: " + t.getDescription());
            System.out.println("Status " + t.getStatus());
            System.out.println("----------------------------");
        }
    }

    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TarefaController tarefaController = new TarefaController();

        int i;

        do {

            System.out.println(
                    "1 - Adicionar tarefa\n" +
                    "2 - Listar tarefas\n" +
                    "0 - finalizar");
            i = scanner.nextInt();
            scanner.nextLine();

            switch (i) {
                case 1:
                    System.out.println("digite o nome");
                    String nome = scanner.nextLine();

                    System.out.println("digite a desc");
                    String description = scanner.nextLine();

                    System.out.println("essa tarefa já foi concluida? y/n");
                    String conclusao = scanner.nextLine();
                    Boolean status;

                    if (conclusao.equals("y")){
                        status = true;
                    } else {
                        status = false;
                    }

                    tarefaController.criarNovaTarefa(nome, description, status);
                    break;
                case 2:
                    ArrayList<Tarefa>TodasAsTarefas = tarefaController.listarTodasAsTarefas();
                    printLista(TodasAsTarefas);
                    break;
                default:
                    break;
            }

        } while (i != 0);
    }
}
