package EstrategiasAlocacaoMemoria;

import Entidades.BlocoMemoria;
import java.util.List;

public class FirstFit implements InterfaceEstrategiaAlocacao {
    @Override
    public BlocoMemoria selecionar(List<BlocoMemoria> blocos, int tamanhoNecessario) {
        for (BlocoMemoria bloco : blocos) {
            if (bloco.estaLivre() && bloco.getTamanho() >= tamanhoNecessario) {
                return bloco;
            }
        }
        return null;
    }
    @Override
    public String getNome() {
        return "First-Fit";
    }
}
