package EstrategiasAlocacaoMemoria;

import Entidades.BlocoMemoria;
import java.util.List;

public class CircularFit implements InterfaceEstrategiaAlocacao {
    private int ultimoIndice = 0;
    @Override
    public BlocoMemoria selecionar(List<BlocoMemoria> blocos, int tamanhoNecessario) {
        int n = blocos.size();
        for (int offset = 0; offset < n; offset++) {
            int idx = (ultimoIndice + offset) % n;
            BlocoMemoria bloco = blocos.get(idx);
            if (bloco.estaLivre() && bloco.getTamanho() >= tamanhoNecessario) {
                ultimoIndice = (idx + 1) % n;
                return bloco;
            }
        }
        return null;
    }
    @Override
    public String getNome() {
        return "Circular-Fit";
    }
}
