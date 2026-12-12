package br.com.futebolmanager;

public class Movimentacao {

    private final double PATROCINIO = 100000.0;

    // Avança o jogador pelo tabuleiro
    public void avancar(Jogador jogador, int casas) {

        if (jogador == null || !jogador.isAtivo()) {
            return;
        }

        for (int i = 0; i < casas; i++) {

            Casa atual = jogador.getPosicaoAtual();

            if (atual != null) {

                jogador.setPosicaoAtual(atual.getProximo());

                Casa destino = jogador.getPosicaoAtual();

                // Verifica se chegou ao Início
                if (destino != null && destino.getNome().equals("Início")) {

                    jogador.concluirTemporada();

                    if (jogador.getVoltasPendentes() > 0) {

                        jogador.removerVoltaPendente();

                        System.out.println("Volta pendente concluída. Sem patrocínio.");

                    } else {

                        jogador.adicionarSaldo(PATROCINIO);

                        System.out.println(jogador.getNome()
                                + " recebeu R$ 100.000,00 de patrocínio!");
                    }
                }
            }
        }
    }

    // Retrocede o jogador pelo tabuleiro
    public void retroceder(Jogador jogador, int casas) {

        if (jogador == null || !jogador.isAtivo()) {
            return;
        }

        Casa inicial = jogador.getPosicaoAtual();

        // Verifica se está saindo do Início pelo sentido contrário
        if (casas > 0 && inicial != null
                && inicial.getNome().equals("Início")) {

            jogador.adicionarVoltaPendente();

            System.out.println("Uma volta pendente foi registrada.");
        }

        for (int i = 0; i < casas; i++) {

            Casa atual = jogador.getPosicaoAtual();

            if (atual != null) {
                jogador.setPosicaoAtual(atual.getAnterior());
            }
        }
    }
}