package InterfaceUsuario;

import EstrategiasAlocacaoMemoria.InterfaceEstrategiaAlocacao;
import Fabricas.FabricaEstrategias;
import Gerenciadores.GerenciadorMemoria;
import Gerenciadores.ProcessadorArquivo;
import java.util.Scanner;

public class InterfaceInterativa {
    private GerenciadorMemoria gerenciador;
    private final Scanner scanner;

    public InterfaceInterativa() {
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        configurarMemoria();
        processarArquivo();
        System.out.println("\nExecução finalizada.");
    }

    private void configurarMemoria() {
        System.out.print("Tamanho da memória (potência de 2): ");
        int tamanho = scanner.nextInt();
        scanner.nextLine();
        System.out.println("\nPolíticas disponíveis:");
        System.out.println("  1. First-Fit");
        System.out.println("  2. Best-Fit");
        System.out.println("  3. Worst-Fit");
        System.out.println("  4. Circular-Fit");
        System.out.print("\nEscolha a política (1-4): ");
        int escolha = scanner.nextInt();
        scanner.nextLine();
        String[] politicas = { "FIRST-FIT", "BEST-FIT", "WORST-FIT", "CIRCULAR-FIT" };
        String politica = politicas[escolha - 1];
        InterfaceEstrategiaAlocacao estrategia = FabricaEstrategias.criar(politica);
        this.gerenciador = new GerenciadorMemoria(tamanho, estrategia);
        System.out.println("\n" + "=".repeat(70));
        System.out.println("Memória: " + tamanho + " | Política: " + estrategia.getNome());
        System.out.println("=".repeat(70));
    }

    private void processarArquivo() {
        System.out.print("\nInforme o nome do arquivo de comandos (.txt): ");
        String nomeArquivo = scanner.nextLine().trim();
        ProcessadorArquivo processador = new ProcessadorArquivo(gerenciador);
        processador.processar(nomeArquivo);
    }
}