package controller;

import model.Tarefa;
import model.TarefaRepository;

import java.util.ArrayList;

public class TarefaController {
    TarefaRepository tarefaRepository = new TarefaRepository();

    public void criarNovaTarefa(String name, String description, Boolean status){
        Tarefa novaTarefa = new Tarefa(name, description, status);
        tarefaRepository.adicionarTarefa(novaTarefa);
    }

    public ArrayList<Tarefa> listarTodasAsTarefas() {
        return tarefaRepository.getListaDeTarefas();
    }
}
