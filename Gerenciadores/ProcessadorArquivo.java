package Gerenciadores;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class ProcessadorArquivo {
    private final GerenciadorMemoria gerenciador;

    public ProcessadorArquivo(GerenciadorMemoria gerenciador) {
        this.gerenciador = gerenciador;
    }

    public void processar(String caminhoArquivo) {
        exibirCabecalho();
        exibirEstado("Estado Inicial");
        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            int numeroLinha = 0;
            while ((linha = br.readLine()) != null) {
                numeroLinha++;
                linha = linha.trim();
                if (linha.isEmpty() || linha.startsWith("#")) {
                    continue;
                }
                System.out.println("\nComando: " + linha);
                try {
                    processarComando(linha);
                    exibirEstado(null);
                } catch (Exception e) {
                    System.out.println("  ✗ Erro na linha " + numeroLinha + ": " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("✗ Erro ao ler arquivo: " + e.getMessage());
        }
    }

    private void processarComando(String linha) {
        if (linha.startsWith("IN(")) {
            processarIn(linha);
        } else if (linha.startsWith("OUT(")) {
            processarOut(linha);
        } else {
            throw new IllegalArgumentException("Comando desconhecido");
        }
    }

    private void processarIn(String linha) {
        String conteudo = linha.substring(3, linha.length() - 1);
        String[] partes = conteudo.split(",");
        String processo = partes[0].trim();
        int tamanho = Integer.parseInt(partes[1].trim());
        gerenciador.alocar(processo, tamanho);
    }

    private void processarOut(String linha) {
        String processo = linha.substring(4, linha.length() - 1).trim();
        gerenciador.liberar(processo);
    }

    private void exibirCabecalho() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("         SIMULADOR DE GERENCIAMENTO DE MEMÓRIA");
        System.out.println("=".repeat(70));
        System.out.println("Tamanho da Memória: " + gerenciador.getTamanhoTotal());
        System.out.println("Política de Alocação: " + gerenciador.getNomeEstrategia());
        System.out.println("=".repeat(70) + "\n");
    }

    private void exibirEstado(String titulo) {
        if (titulo != null) {
            System.out.println(titulo + ":");
        }
        List<Integer> blocosLivres = gerenciador.getblocosMemoriaLivres();
        if (blocosLivres.isEmpty()) {
            System.out.println("  Blocos Livres: Nenhum (memória totalmente ocupada)");
        } else {
            System.out.print("  Blocos Livres: ");
            for (int tamanho : blocosLivres) {
                System.out.print(tamanho + " | ");
            }
            System.out.println();
        }
        System.out.println("  Memória: " + gerenciador.visualizar());
        System.out.println("  Espaço Livre Total: " + gerenciador.getEspacoLivreTotal());
    }
}
