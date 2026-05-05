package receiver;

import model.Tarefa;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorTarefas {

    private List<Tarefa> tarefas = new ArrayList<>();

    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
        System.out.println("Tarefa adicionada: " + tarefa.getDescricao());
    }

    public Tarefa removerUltimaTarefa() {
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa para remover.");
            return null;
        }
        Tarefa removida = tarefas.remove(tarefas.size() - 1);
        System.out.println("Tarefa removida: " + removida.getDescricao());
        return removida;
    }

    public void restaurarTarefa(Tarefa tarefa) {
        if (tarefa != null) {
            tarefas.add(tarefa);
            System.out.println("Tarefa restaurada: " + tarefa.getDescricao());
        }
    }

    public Tarefa buscarPorDescricao(String descricao) {
        for (Tarefa t : tarefas) {
            if (t.getDescricao().equals(descricao)) {
                return t;
            }
        }
        return null;
    }

    public void concluirTarefa(String descricao) {
        Tarefa t = buscarPorDescricao(descricao);
        if (t != null) {
            t.concluir();
            System.out.println("Tarefa concluída: " + descricao);
        }
    }

    public void desfazerConclusao(String descricao) {
        Tarefa t = buscarPorDescricao(descricao);
        if (t != null) {
            t.desfazerConclusao();
            System.out.println("Tarefa voltou para pendente: " + descricao);
        }
    }

    public void listarTarefas() {
        System.out.println("\n--- Lista de Tarefas ---");
        for (Tarefa t : tarefas) {
            System.out.println(t);
        }
    }
}