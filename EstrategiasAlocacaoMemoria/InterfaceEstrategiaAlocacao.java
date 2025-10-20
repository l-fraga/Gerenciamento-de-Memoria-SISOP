package EstrategiasAlocacaoMemoria;

import Entidades.BlocoMemoria;
import java.util.List;

public interface InterfaceEstrategiaAlocacao {
    BlocoMemoria selecionar(List<Entidades.BlocoMemoria> blocos, int tamanhoNecessario);
    String getNome();
}
