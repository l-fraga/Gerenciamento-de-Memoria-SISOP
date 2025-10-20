package EstrategiasAlocacaoMemoria;

import Entidades.BlocoMemoria;
import java.util.List;

public class BestFit implements InterfaceEstrategiaAlocacao {
    @Override
    public BlocoMemoria selecionar(List<BlocoMemoria> blocos, int tamanhoNecessario) {
        BlocoMemoria melhor = null;
        for (BlocoMemoria bloco : blocos) {
            if (bloco.estaLivre() && bloco.getTamanho() >= tamanhoNecessario) {
                if (melhor == null || bloco.getTamanho() < melhor.getTamanho()) {
                    melhor = bloco;
                }
            }
        }
        return melhor;
    }
    @Override
    public String getNome() {
        return "Best-Fit";
    }
}
