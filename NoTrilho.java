public class NoTrilho {

    private TipoNo tipo;
    private NoTrilho proximo;
    private NoTrilho anterior;
    private Estacao estacao;

    public NoTrilho(TipoNo tipo) {
        this.tipo = tipo;
        this.proximo = null;
        this.anterior = null;
        this.estacao = null;
    }

    public TipoNo getTipo() {
        return tipo;
    }

    public void setTipo(TipoNo tipo) {
        this.tipo = tipo;
    }

    public NoTrilho getProximo() {
        return proximo;
    }

    public void setProximo(NoTrilho proximo) {
        this.proximo = proximo;
    }

    public NoTrilho getAnterior() {
        return anterior;
    }

    public void setAnterior(NoTrilho anterior) {
        this.anterior = anterior;
    }

    public Estacao getEstacao() {
        return estacao;
    }

    public void setEstacao(Estacao estacao) {
        this.estacao = estacao;
    }

    @Override
    public String toString() {
        return "NoTrilho{" +
                "tipo=" + tipo +
                '}';
    }
}