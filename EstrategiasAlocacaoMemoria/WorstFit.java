package EstrategiasAlocacaoMemoria;

import Entidades.BlocoMemoria;
import java.util.List;

public class WorstFit implements InterfaceEstrategiaAlocacao {
    @Override
    public BlocoMemoria selecionar(List<BlocoMemoria> blocos, int tamanhoNecessario) {
        BlocoMemoria pior = null;
        for (BlocoMemoria bloco : blocos) {
            if (bloco.estaLivre() && bloco.getTamanho() >= tamanhoNecessario) {
                if (pior == null || bloco.getTamanho() > pior.getTamanho()) {
                    pior = bloco;
                }
            }
        }
        return pior;
    }
    @Override
    public String getNome() {
        return "Worst-Fit";
    }
}
