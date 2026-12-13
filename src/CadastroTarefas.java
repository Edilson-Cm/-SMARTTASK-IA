import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CadastroTarefas {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        List<Tarefas> tarefas = new ArrayList<>();
        while (true){
        System.out.println("----SMARTTASK IA----\n" +
                "1: Cadastrar tarefas\n" +
                "2: Listar Tarefas\n" +
                "3: Remover Tarefa\n" +
                "4: Analisar tarefas com IA\n" +
                "5: Sxair");
        var decide = scan.nextInt();


            switch (decide) {
                case 1:
                    scan.nextLine();
                    Tarefas minhatarefa = new Tarefas();
                    System.out.println("Nome da tarefa: ");
                    minhatarefa.setNome(scan.nextLine());

                    System.out.println("Descrição da tarefa: ");
                    minhatarefa.setDescricao(scan.nextLine());

                    System.out.println("Diga a duração em horas da tarefa: ");
                    minhatarefa.setDuracao(scan.nextLine());
                    System.out.println("Diga o prazo final para tarefa: ");
                    minhatarefa.setPrazo(scan.nextLine());
                    System.out.println("Numa escala de 1 a 5, diga a importancia da tarefa:");
                    minhatarefa.setImportancia(scan.nextInt());
                    System.out.println(minhatarefa.classificaTarefa());
                    tarefas.add(minhatarefa);
                    System.out.println("Tarefa criada com sucesso!");
                    break;
                case 2:
                    System.out.println("Lista das tarefas: ");
                    for (Tarefas tarefa : tarefas) {
                        System.out.println(tarefa);
                    }
                    break;
                case 3:
                    for (int i = 0; i < tarefas.size(); i++) {
                        System.out.println(i+" - "+tarefas.get(i));
                    }
                    System.out.println("Qual tarefa deseja excluir?");
                    var escolha = scan.nextInt();
                    if (escolha >= 0 && escolha < tarefas.size()) {
                        tarefas.remove(escolha);
                        System.out.println("Tarefa eliminada com sucesso!");
                    } else {
                        System.out.println("Índice inválido!");
                    }

            }
        }
    }
}
