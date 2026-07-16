import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Relatorio {

    public void gerar(Trilho trilho) {

        try {

            PrintWriter writer = new PrintWriter(new FileWriter("relatorio.txt"));

            writer.println("=====================================");
            writer.println("RELATÓRIO DA SIMULAÇÃO");
            writer.println("=====================================");
            writer.println();

            NoTrilho atual = trilho.getInicio();

            while (atual != null) {

                if (atual.getTipo() == TipoNo.ESTACAO) {

                    Estacao estacao = atual.getEstacao();

                    writer.println(estacao.getNome());
                    writer.println("Embarques: " + estacao.getTotalEmbarques());
                    writer.println("Desembarques: " + estacao.getTotalDesembarques());

                }

                atual = atual.getProximo();
            }

            writer.close();

            System.out.println("Relatório gerado com sucesso!");

        } catch (IOException e) {

            System.out.println("Erro ao gerar relatório.");
            e.printStackTrace();

        }
    }
}