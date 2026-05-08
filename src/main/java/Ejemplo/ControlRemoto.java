package Ejemplo;

import java.util.Stack;

public class ControlRemoto {
    private Command comando;
    private Stack<Command> historialDeshacer = new Stack<>();
    private Stack<Command> historialRehacer = new Stack<>();

    public void setComando(Command comando) {
        this.comando = comando;
    }

    public void presionarBoton() {
        if (comando != null) {
            comando.ejecutar();
            historialDeshacer.push(comando);
            historialRehacer.clear();
        } else {
            System.out.println("No hay comando asignado.");
        }
    }

    public void presionarBotonDeshacer() {
        if (!historialDeshacer.isEmpty()) {
            Command comandoDeshacer = historialDeshacer.pop();
            comandoDeshacer.deshacer();
            historialRehacer.push(comandoDeshacer);
        } else {
            System.out.println("Nada que deshacer.");
        }
    }

    public void presionarBotonRehacer() {
        if (!historialRehacer.isEmpty()) {
            System.out.print("[REDO] ");
            Command comandoRehacer = historialRehacer.pop();
            comandoRehacer.ejecutar();
            historialDeshacer.push(comandoRehacer);
        } else {
            System.out.println("Nada que rehacer.");
        }
    }
}
