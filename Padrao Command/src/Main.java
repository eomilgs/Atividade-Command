import Command.AdicionarTarefaCommand;
import Command.ConcluirTarefaCommand;
import invoker.PainelControle;
import receiver.GerenciadorTarefas;

public class Main {
    public static void main(String[] args) {

        GerenciadorTarefas gerenciador = new GerenciadorTarefas();
        PainelControle painel = new PainelControle();


        painel.executarComando(new AdicionarTarefaCommand(gerenciador, "Estudar Command"));
        painel.executarComando(new AdicionarTarefaCommand(gerenciador, "Implementar exercício"));
        painel.executarComando(new ConcluirTarefaCommand(gerenciador, "Estudar Command"));

        painel.desfazerUltimoComando();

        painel.adicionarNaFila(new AdicionarTarefaCommand(gerenciador, "Revisar Observer"));
        painel.adicionarNaFila(new AdicionarTarefaCommand(gerenciador, "Estudar Chain of Responsibility"));
        painel.adicionarNaFila(new ConcluirTarefaCommand(gerenciador, "Implementar exercício"));

        painel.processarFila();

        gerenciador.listarTarefas();
    }
}