package Entidades;

public class BlocoMemoria {
    private int inicio;
    private int tamanho;
    private String processo;

    public BlocoMemoria(int inicio, int tamanho) {
        this(inicio, tamanho, null);
    }

    public BlocoMemoria(int inicio, int tamanho, String processo) {
        this.inicio = inicio;
        this.tamanho = tamanho;
        this.processo = processo;
    }

    public boolean estaLivre() {
        return processo == null;
    }

    public void liberar() {
        this.processo = null;
    }

    public int getInicio() { return inicio; }
    public int getTamanho() { return tamanho; }
    public void setTamanho(int tamanho) { this.tamanho = tamanho; }
    public String getProcesso() { return processo; }
    public void setProcesso(String processo) { this.processo = processo; }

    @Override
    public String toString() {
        return estaLivre() ? "[Livre:" + tamanho + "]" : "[" + processo + ":" + tamanho + "]";
    }
}
