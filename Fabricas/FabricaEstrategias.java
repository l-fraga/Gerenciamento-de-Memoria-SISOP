package Fabricas;

import EstrategiasAlocacaoMemoria.*;

public class FabricaEstrategias {
    public static InterfaceEstrategiaAlocacao criar(String nome) {
        switch (nome.toUpperCase()) {
            case "FIRST-FIT":
                return new FirstFit();
            case "BEST-FIT":
                return new BestFit();
            case "WORST-FIT":
                return new WorstFit();
            case "CIRCULAR-FIT":
                return new CircularFit();
            default:
                throw new IllegalArgumentException("Estratégia inválida: " + nome);
        }
    }
}
