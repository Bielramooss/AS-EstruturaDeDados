package br.com.futebolmanager;

public class SistemaCartas {

    private Baralho baralho;
    private Movimentacao movimentacao;
    private Carta ultimaCartaExecutada;

    // Construtor
    public SistemaCartas(Baralho baralho, Movimentacao movimentacao) {
        this.baralho = baralho;
        this.movimentacao = movimentacao;
    }

    public Carta getUltimaCartaExecutada() {
        return ultimaCartaExecutada;
    }

    // Compra e exibe uma carta
    public Carta comprarCarta() {

        Carta carta = baralho.comprarCarta();

        if (carta == null) {
            System.out.println("Não há cartas disponíveis.");
            return null;
        }

        System.out.println("\n===== CARTA SORTEADA =====");
        carta.exibirCarta();

        return carta;
    }

    // Aplica o efeito financeiro da carta
    public void aplicarEfeitoFinanceiro(Jogador jogador, Carta carta) {

        if (jogador == null || carta == null || !jogador.isAtivo()) {
            return;
        }

        double valor = carta.getValor();

        if (valor > 0) {

            jogador.adicionarSaldo(valor);

            System.out.println(jogador.getNome()
                    + " recebeu R$ " + valor + ".");

        } else if (valor < 0) {

            SistemaPagamentos pagamentos = new SistemaPagamentos();

            pagamentos.pagarDivida(jogador, Math.abs(valor), null);

        }
    }

    // Aplica o efeito de movimentação da carta
    public void aplicarEfeitoMovimento(Jogador jogador, Carta carta, Tabuleiro tabuleiro) {

        if (jogador == null || carta == null || tabuleiro == null || !jogador.isAtivo()) {
            return;
        }

        int movimento = carta.getMovimento();

        if (movimento > 0) {

            System.out.println(jogador.getNome()
                    + " avançará " + movimento + " casas.");

            movimentacao.avancar(jogador, movimento);

        } else if (movimento < 0) {

            System.out.println(jogador.getNome()
                    + " retrocederá " + Math.abs(movimento) + " casas.");

            movimentacao.retroceder(jogador, Math.abs(movimento));

        } else {

            System.out.println("A carta não altera a posição do jogador.");
        }
    }

    public java.util.ArrayList<String> listarCartasDisponiveis() {
        return baralho.listarCartasDisponiveis();
    }

    // Executa todo o processo de uma carta
    public int executarCarta(Jogador jogador, Tabuleiro tabuleiro) {

        ultimaCartaExecutada = null;

        if (jogador == null || tabuleiro == null || !jogador.isAtivo()) {
            return 0;
        }

        Carta carta = comprarCarta();

        if (carta == null) {
            return 0;
        }

        ultimaCartaExecutada = carta;
        aplicarEfeitoFinanceiro(jogador, carta);

        int movimento = 0;

        if (jogador.isAtivo()) {
            movimento = carta.getMovimento();
            aplicarEfeitoMovimento(jogador, carta, tabuleiro);
        }

        baralho.descartarCarta(carta);

        return movimento;
    }

    // Executa uma carta específica durante os testes
    public int executarCartaManual(Jogador jogador, Tabuleiro tabuleiro, String descricao) {

        ultimaCartaExecutada = null;

        if (jogador == null || tabuleiro == null || !jogador.isAtivo()) {
            return 0;
        }

        Carta carta = baralho.comprarCartaManual(descricao);

        if (carta == null) {
            return 0;
        }

        ultimaCartaExecutada = carta;
        aplicarEfeitoFinanceiro(jogador, carta);

        int movimento = carta.getMovimento();
        if (jogador.isAtivo()) {
            aplicarEfeitoMovimento(jogador, carta, tabuleiro);
        }

        baralho.descartarCarta(carta);
        return movimento;
    }
}