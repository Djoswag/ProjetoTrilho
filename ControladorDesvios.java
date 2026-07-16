import java.util.ArrayList;

public class ControladorDesvios {

    public boolean podeAvancar(Trem trem, ArrayList<Trem> trens) {

        NoTrilho proximoNo;

        // Descobre para onde o trem vai
        if (trem.getSentido() == Sentido.A_PARA_B) {

            proximoNo = trem.getPosicaoAtual().getProximo();

        } else {

            proximoNo = trem.getPosicaoAtual().getAnterior();

        }

        // Se chegou ao fim do trilho
        if (proximoNo == null) {
            return false;
        }

        // Verifica todos os outros trens
        for (Trem outroTrem : trens) {

            // Ignora ele mesmo
            if (outroTrem == trem) {
                continue;
            }

            // Se outro trem está exatamente onde este quer entrar
            if (outroTrem.getPosicaoAtual() == proximoNo) {

                return false;

            }

        }

        // Caminho livre
        return true;
    }

}