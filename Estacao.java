public class Estacao {

    private String nome;
    private int totalEmbarques;
    private int totalDesembarques;

    public Estacao(String nome) {
        this.nome = nome;
        this.totalEmbarques = 0;
        this.totalDesembarques = 0;
    }

    public void registrarEmbarque(int quantidade) {
        totalEmbarques += quantidade;
    }

    public void registrarDesembarque(int quantidade) {
        totalDesembarques += quantidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getTotalEmbarques() {
        return totalEmbarques;
    }

    public void setTotalEmbarques(int totalEmbarques) {
        this.totalEmbarques = totalEmbarques;
    }

    public int getTotalDesembarques() {
        return totalDesembarques;
    }

    public void setTotalDesembarques(int totalDesembarques) {
        this.totalDesembarques = totalDesembarques;
    }

    @Override
    public String toString() {
        return "Estacao{" +
                "nome='" + nome + '\'' +
                ", embarques=" + totalEmbarques +
                ", desembarques=" + totalDesembarques +
                '}';
    }
}