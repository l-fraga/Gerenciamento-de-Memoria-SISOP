package Gerenciadores;

import Entidades.BlocoMemoria;
import EstrategiasAlocacaoMemoria.InterfaceEstrategiaAlocacao;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorMemoria {
    private int tamanhoTotal;
    private InterfaceEstrategiaAlocacao estrategia;
    private List<BlocoMemoria> blocos;

    public GerenciadorMemoria(int tamanhoTotal, InterfaceEstrategiaAlocacao estrategia) {
        validarTamanho(tamanhoTotal);
        this.tamanhoTotal = tamanhoTotal;
        this.estrategia = estrategia;
        this.blocos = new ArrayList<>();
        this.blocos.add(new BlocoMemoria(0, tamanhoTotal));
    }

    private void validarTamanho(int tamanho) {
        if (tamanho <= 0 || (tamanho & (tamanho - 1)) != 0) {
            throw new IllegalArgumentException("Tamanho deve ser potência de 2. Recebido: " + tamanho);
        }
    }

    public boolean alocar(String processo, int tamanho) {
        BlocoMemoria bloco = estrategia.selecionar(blocos, tamanho);
        if (bloco == null) {
            System.out.println("  ✗ ESPAÇO INSUFICIENTE DE MEMÓRIA para " + processo);
            return false;
        }
        int idx = blocos.indexOf(bloco);
        BlocoMemoria novoBloco = new BlocoMemoria(bloco.getInicio(), tamanho, processo);
        if (bloco.getTamanho() > tamanho) {
            BlocoMemoria blocoRestante = new BlocoMemoria(bloco.getInicio() + tamanho, bloco.getTamanho() - tamanho);
            blocos.set(idx, novoBloco);
            blocos.add(idx + 1, blocoRestante);
        } else {
            blocos.set(idx, novoBloco);
        }
        System.out.println("  ✓ Processo " + processo + " alocado com " + tamanho + " unidades");
        mesclarBlocosLivres();
        return true;
    }

    public boolean liberar(String processo) {
        int idx = encontrarProcesso(processo);
        if (idx == -1) {
            System.out.println("  ✗ Processo " + processo + " não encontrado");
            return false;
        }
        blocos.get(idx).liberar();
        mesclarBlocosLivres();
        System.out.println("  ✓ Processo " + processo + " liberado");
        return true;
    }

    private int encontrarProcesso(String processo) {
        for (int i = 0; i < blocos.size(); i++) {
            if (processo.equals(blocos.get(i).getProcesso())) {
                return i;
            }
        }
        return -1;
    }

    private void mesclarBlocosLivres() {
        int i = 0;
        while (i < blocos.size() - 1) {
            if (blocos.get(i).estaLivre() && blocos.get(i + 1).estaLivre()) {
                blocos.get(i).setTamanho(blocos.get(i).getTamanho() + blocos.get(i + 1).getTamanho());
                blocos.remove(i + 1);
            } else {
                i++;
            }
        }
    }

    public List<Integer> getblocosMemoriaLivres() {
        List<Integer> livres = new ArrayList<>();
        for (BlocoMemoria bloco : blocos) {
            if (bloco.estaLivre()) {
                livres.add(bloco.getTamanho());
            }
        }
        return livres;
    }

    public int getEspacoLivreTotal() {
        int total = 0;
        for (int t : getblocosMemoriaLivres()) {
            total += t;
        }
        return total;
    }

    public String visualizar() {
        StringBuilder sb = new StringBuilder();
        for (BlocoMemoria bloco : blocos) {
            sb.append(bloco.toString()).append(" ");
        }
        return sb.toString().trim();
    }

    public String getNomeEstrategia() {
        return estrategia.getNome();
    }

    public int getTamanhoTotal() {
        return tamanhoTotal;
    }
}
