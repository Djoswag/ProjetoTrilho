public class RelogioSimulacao {

    private int hora;
    private int minuto;

    public RelogioSimulacao() {
        this.hora = 8;
        this.minuto = 0;
    }

    // Avança exatamente 1 minuto
    public void avancarMinuto() {

        minuto++;

        if (minuto == 60) {
            minuto = 0;
            hora++;
        }
    }

    // Verifica se a simulação terminou (após 17:30)
    public boolean fimSimulacao() {

        return hora > 17 || (hora == 17 && minuto > 30);

    }

    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public int getMinuto() {
        return minuto;
    }

    public void setMinuto(int minuto) {
        this.minuto = minuto;
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d", hora, minuto);
    }

}