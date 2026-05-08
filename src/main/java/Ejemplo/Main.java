package Ejemplo;

public class Main {
    public static void main(String[] args) {
        Luz luzSala = new Luz();

        Command encender = new EncenderLuzCommand(luzSala);
        Command apagar = new ApagarLuzCommand(luzSala);

        ControlRemoto control = new ControlRemoto();

        System.out.println("--- Ejecutando acciones normales ---");
        control.setComando(encender);
        control.presionarBoton();
        
        control.setComando(apagar);
        control.presionarBoton();

        System.out.println("\n--- Probando UNDO (Deshacer) ---");
        control.presionarBotonDeshacer();
        control.presionarBotonDeshacer();
        control.presionarBotonDeshacer();

        System.out.println("\n--- Probando REDO (Rehacer) ---");
        control.presionarBotonRehacer();
        control.presionarBotonRehacer();
        control.presionarBotonRehacer();
    }
}