package invoker;

import Command.Command;

import java.util.*;

public class PainelControle {

    private Stack<Command> historico = new Stack<>();
    private Queue<Command> fila = new LinkedList<>();

    public void executarComando(Command command) {
        command.execute();
        historico.push(command);
    }

    public void desfazerUltimoComando() {
        if (!historico.isEmpty()) {
            System.out.println("\nDesfazendo último comando...");
            Command ultimo = historico.pop();
            ultimo.undo();
        } else {
            System.out.println("Nada para desfazer.");
        }
    }

    public void adicionarNaFila(Command command) {
        fila.add(command);
        System.out.println("Comando adicionado na fila.");
    }

    public void processarFila() {
        System.out.println("\nProcessando fila...");
        while (!fila.isEmpty()) {
            Command cmd = fila.poll();
            cmd.execute();
            historico.push(cmd);
        }
    }
}