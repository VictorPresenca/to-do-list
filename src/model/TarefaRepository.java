package model;

import java.util.ArrayList;

public class TarefaRepository {
    ArrayList<Tarefa>ListaDeTarefas = new ArrayList<>();

    public void adicionarTarefa(Tarefa novaTarefa){
        ListaDeTarefas.add(novaTarefa);
    }

    public ArrayList<Tarefa> getListaDeTarefas() {
        return ListaDeTarefas;
    }
}
