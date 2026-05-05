package Command;

import model.Tarefa;
import receiver.GerenciadorTarefas;

public class RemoverUltimaTarefaCommand implements Command {

    private GerenciadorTarefas gerenciador;
    private Tarefa tarefaRemovida;

    public RemoverUltimaTarefaCommand(GerenciadorTarefas gerenciador) {
        this.gerenciador = gerenciador;
    }

    @Override
    public void execute() {
        tarefaRemovida = gerenciador.removerUltimaTarefa();
    }

    @Override
    public void undo() {
        gerenciador.restaurarTarefa(tarefaRemovida);
    }
}