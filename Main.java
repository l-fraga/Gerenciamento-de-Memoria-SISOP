import InterfaceUsuario.InterfaceInterativa;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║     SIMULADOR DE GERENCIAMENTO DE MEMÓRIA - SO TP2        ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println("\nIniciando modo interativo...\n");
        InterfaceInterativa ui = new InterfaceInterativa();
        ui.iniciar();
    }
}