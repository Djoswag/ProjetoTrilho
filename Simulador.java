import java.util.ArrayList;
import java.util.Random;

public class Simulador {

    private Trilho trilho;
    private RelogioSimulacao relogio;
    private ArrayList<Trem> trens;
    private ControladorDesvios controladorDesvios;

    public Simulador() {

        trilho = new Trilho();

        int numeroEstacoes = (int) (Math.random() * 21) + 10;
        trilho.construirTrilho(numeroEstacoes);

        relogio = new RelogioSimulacao();

        trens = new ArrayList<>();

        controladorDesvios = new ControladorDesvios();
    }

    public void iniciarSimulacao() {

        while (!relogio.fimSimulacao()) {

            criarTrens();

            moverTrens();

            processarEstacoes();

            removerTrens();

            mostrarStatus();

            relogio.avancarMinuto();
        }

        gerarRelatorio();
    }

    private void criarTrens() {

        if (relogio.getMinuto() == 0 || relogio.getMinuto() == 30) {

            Random random = new Random();

            int passageirosA = random.nextInt(41) + 10;
            int passageirosB = random.nextInt(41) + 10;

            Trem tremA = new Trem(
                    trens.size() + 1,
                    passageirosA,
                    trilho.getInicio(),
                    Sentido.A_PARA_B
            );

            Trem tremB = new Trem(
                    trens.size() + 2,
                    passageirosB,
                    trilho.getFim(),
                    Sentido.B_PARA_A
            );

            trens.add(tremA);
            trens.add(tremB);

            System.out.println("\n======================================");
            System.out.println("Hora: " + relogio.getHora() + ":" +
                    String.format("%02d", relogio.getMinuto()));

            System.out.println("Novo trem saiu do Ponto A");
            System.out.println("Passageiros: " + passageirosA);

            System.out.println("Novo trem saiu do Ponto B");
            System.out.println("Passageiros: " + passageirosB);

            System.out.println("======================================");
        }
    }

    private void moverTrens() {

        for (Trem trem : trens) {

            if (trem.getTempoParado() > 0) {

                trem.setTempoParado(
                        trem.getTempoParado() - 1
                );

                continue;
            }

            if (!controladorDesvios.podeAvancar(trem, trens)) {

                System.out.println("Trem " + trem.getId()
                        + " aguardando no desvio.");

                continue;
            }

            if (trem.getSentido() == Sentido.A_PARA_B) {

                if (trem.getPosicaoAtual().getProximo() != null) {

                    trem.setPosicaoAtual(
                            trem.getPosicaoAtual().getProximo()
                    );
                }

            } else {

                if (trem.getPosicaoAtual().getAnterior() != null) {

                    trem.setPosicaoAtual(
                            trem.getPosicaoAtual().getAnterior()
                    );
                }
            }
        }
    }

    private void processarEstacoes() {

        Random random = new Random();

        for (Trem trem : trens) {

            if (trem.getPosicaoAtual().getTipo() == TipoNo.ESTACAO) {

                int limite = Math.min(10, trem.getPassageiros());

                int totalDesembarques;
                int totalEmbarques;

                do {

                    totalDesembarques = random.nextInt(limite + 1);

                    totalEmbarques = random.nextInt(11);

                } while ((totalDesembarques + totalEmbarques) % 2 != 0);

                trem.setPassageiros(
                        trem.getPassageiros()
                                - totalDesembarques
                                + totalEmbarques
                );

                Estacao estacao = trem.getPosicaoAtual().getEstacao();

                estacao.setTotalDesembarques(
                        estacao.getTotalDesembarques()
                                + totalDesembarques
                );

                estacao.setTotalEmbarques(
                        estacao.getTotalEmbarques()
                                + totalEmbarques
                );

                int tempoParada =
                        (totalDesembarques + totalEmbarques + 1) / 2;

                if (tempoParada == 0) {
                    tempoParada = 1;
                }

                trem.setTempoParado(tempoParada);

                System.out.println();

                System.out.println("====== ESTAÇÃO ======");

                System.out.println(estacao.getNome());

                System.out.println("Trem: " + trem.getId());

                System.out.println("Desembarcaram: " + totalDesembarques);

                System.out.println("Embarcaram: " + totalEmbarques);

                System.out.println("Passageiros atuais: "
                        + trem.getPassageiros());

                System.out.println("Tempo parado: "
                        + tempoParada + " minuto(s)");

                System.out.println("=====================");
            }
        }
    }

    private void removerTrens() {

        for (int i = trens.size() - 1; i >= 0; i--) {

            Trem trem = trens.get(i);

            if (trem.getSentido() == Sentido.A_PARA_B &&
                    trem.getPosicaoAtual().getTipo() == TipoNo.PONTO_B) {

                System.out.println();

                System.out.println("Trem "
                        + trem.getId()
                        + " chegou ao Ponto B.");

                trens.remove(i);
            }

            else if (trem.getSentido() == Sentido.B_PARA_A &&
                    trem.getPosicaoAtual().getTipo() == TipoNo.PONTO_A) {

                System.out.println();

                System.out.println("Trem "
                        + trem.getId()
                        + " chegou ao Ponto A.");

                trens.remove(i);
            }
        }
    }

    private void mostrarStatus() {

        System.out.println();

        System.out.println("========================================");

        System.out.println(
                "Hora Atual: "
                        + relogio.getHora()
                        + ":"
                        + String.format("%02d",
                        relogio.getMinuto())
        );

        System.out.println("Quantidade de Trens: "
                + trens.size());

        System.out.println("----------------------------------------");

        for (Trem trem : trens) {

            System.out.println(
                    "Trem "
                            + trem.getId()
            );

            System.out.println(
                    "Sentido: "
                            + trem.getSentido()
            );

            System.out.println(
                    "Passageiros: "
                            + trem.getPassageiros()
            );

            System.out.println(
                    "Posição: "
                            + trem.getPosicaoAtual().getTipo()
            );

            System.out.println(
                    "Tempo parado: "
                            + trem.getTempoParado()
            );

            System.out.println("----------------------------------------");
        }
    }

    private void gerarRelatorio() {


        System.out.println();

        System.out.println("======================================");
        System.out.println("SIMULAÇÃO ENCERRADA");
        System.out.println("Implementar geração do arquivo .txt");
        System.out.println("======================================");
    }

}