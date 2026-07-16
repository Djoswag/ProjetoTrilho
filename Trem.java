public class Trem {

    private int id;
    private int passageiros;
    private NoTrilho posicaoAtual;
    private int tempoParado;
    private Sentido sentido;

    public Trem(int id, int passageiros, NoTrilho posicaoAtual, Sentido sentido) {
        this.id = id;
        this.passageiros = passageiros;
        this.posicaoAtual = posicaoAtual;
        this.sentido = sentido;
        this.tempoParado = 0;
    }

    public void embarcar(int quantidade) {
        passageiros += quantidade;
    }

    public void desembarcar(int quantidade) {
        if (quantidade <= passageiros) {
            passageiros -= quantidade;
        }
    }

    public void mover(NoTrilho novaPosicao) {
        this.posicaoAtual = novaPosicao;
    }

    public int getId() {
        return id;
    }

    public int getPassageiros() {
        return passageiros;
    }

    public void setPassageiros(int passageiros) {
        this.passageiros = passageiros;
    }

    public NoTrilho getPosicaoAtual() {
        return posicaoAtual;
    }

    public void setPosicaoAtual(NoTrilho posicaoAtual) {
        this.posicaoAtual = posicaoAtual;
    }

    public int getTempoParado() {
        return tempoParado;
    }

    public void setTempoParado(int tempoParado) {
        this.tempoParado = tempoParado;
    }

    public Sentido getSentido() {
        return sentido;
    }

    public void setSentido(Sentido sentido) {
        this.sentido = sentido;
    }

    @Override
    public String toString() {
        return "Trem{" +
                "id=" + id +
                ", passageiros=" + passageiros +
                ", tempoParado=" + tempoParado +
                ", sentido=" + sentido +
                '}';
    }
}