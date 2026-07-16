public class Trilho {

    private NoTrilho inicio;
    private NoTrilho fim;

    public Trilho() {
        this.inicio = null;
        this.fim = null;
    }

    public void adicionarNo(NoTrilho novo){
        if (inicio == null){
            inicio = novo;
            fim = novo;
        } else {
            fim.setProximo(novo);
            novo.setAnterior(fim);
            fim = novo;
        }

    }

    public void construirTrilho( int numeroEstacoes){
        adicionarNo(new NoTrilho(TipoNo.PONTO_A));
        //20km de trilho
        for (int i = 1; i <=numeroEstacoes; i++){

            for(int km = 0; km < 20; km++){

                adicionarNo(new NoTrilho(TipoNo.TRILHO));
        }



        //desvio antes da estação
        adicionarNo(new NoTrilho(TipoNo.DESVIO));
        //estação
        NoTrilho noEstacao = new NoTrilho(TipoNo.ESTACAO);
        noEstacao.setEstacao(new Estacao("estação"));
        adicionarNo(noEstacao);

        adicionarNo(new NoTrilho(TipoNo.DESVIO));
    }

        adicionarNo(new NoTrilho(TipoNo.PONTO_B));
    }





    public NoTrilho getInicio() {
        return inicio;
    }

    public void setInicio(NoTrilho inicio) {
        this.inicio = inicio;
    }

    public NoTrilho getFim() {
        return fim;
    }

    public void setFim(NoTrilho fim) {
        this.fim = fim;
    }



    public void imprimirTrilho() {

        NoTrilho atual = inicio;

        while (atual != null) {

            if (atual.getTipo() == TipoNo.ESTACAO) {
                System.out.print("[" + atual.getEstacao().getNome() + "] ");
            } else {
                System.out.print("[" + atual.getTipo() + "] ");
            }

            atual = atual.getProximo();
        }

        System.out.println();
    }


}