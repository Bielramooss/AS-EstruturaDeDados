
package br.com.futebolmanager;

public class Main {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("          FUTEBOL MANAGER");
        System.out.println("       Projeto Individual - ADS");
        System.out.println("======================================");

        System.out.println("\nBem-vindo ao Futebol Manager!");
        System.out.println("Sistema iniciado com sucesso.");

        // ======================================
        // CADASTROS
        // ======================================

        GerenciadorCadastro gerenciador = new GerenciadorCadastro();

        gerenciador.cadastrarJogador("Gabriel", 1000000);
        gerenciador.cadastrarJogador("Jogador 2", 1000000);

        gerenciador.cadastrarClube("Grêmio", 600000, 60000);
        gerenciador.cadastrarClube("Internacional", 650000, 65000);

        System.out.println("\n===== JOGADORES CADASTRADOS =====");
        gerenciador.listarJogadores();

        System.out.println("\n===== CLUBES CADASTRADOS =====");
        gerenciador.listarClubes();

        // ======================================
        // TABULEIRO
        // ======================================

        Tabuleiro tabuleiro = new Tabuleiro();

        tabuleiro.montarTabuleiro(gerenciador.getClubes());

        System.out.println("\n===== TABULEIRO =====");
        tabuleiro.exibirTabuleiro();

        // ======================================
        // TESTE DE VÍNCULO COM CLUBE
        // ======================================

        Jogador jogadorTeste = new Jogador("Teste", 1000000);

        jogadorTeste.setPosicaoAtual(tabuleiro.getInicio());

        Clube clubeTeste = gerenciador.getClubes().get(0);

        System.out.println("\n===== TESTE DE VÍNCULO COM CLUBE =====");

        clubeTeste.exibirInformacoes();

        // ======================================
        // TESTE DE CLUBES DO JOGADOR
        // ======================================

        System.out.println("\n===== TESTE DE CLUBES DO JOGADOR =====");

        System.out.println("Jogador: " + jogadorTeste.getNome());

        jogadorTeste.adicionarClube(clubeTeste);

        System.out.println("Clube adicionado: " + clubeTeste.getNome());

        System.out.println("Quantidade de clubes: "
                + jogadorTeste.getQuantidadeClubes());

        jogadorTeste.removerClube(clubeTeste);

        System.out.println("Quantidade após remoção: "
                + jogadorTeste.getQuantidadeClubes());

        // ======================================
        // TESTE DE COMPRA DE CLUBE
        // ======================================

        System.out.println("\n===== TESTE DE COMPRA DE CLUBE =====");

        SistemaClubes sistemaClubes = new SistemaClubes();

        System.out.println("Saldo antes da compra: R$ "
                + jogadorTeste.getSaldo());

        sistemaClubes.comprarClube(jogadorTeste, clubeTeste);

        System.out.println("Saldo depois da compra: R$ "
                + jogadorTeste.getSaldo());

        System.out.println("Clubes pertencentes ao jogador: "
                + jogadorTeste.getQuantidadeClubes());

        System.out.println("Proprietário do clube: "
                + clubeTeste.getProprietario().getNome());

        // ======================================
        // TESTE DE VENDA DE CLUBE
        // ======================================

        System.out.println("\n===== TESTE DE VENDA DE CLUBE =====");

        sistemaClubes.venderClube(jogadorTeste, clubeTeste);

        System.out.println("Saldo após a venda: R$ "
                + jogadorTeste.getSaldo());

        System.out.println("Clubes pertencentes ao jogador: "
                + jogadorTeste.getQuantidadeClubes());

        System.out.println("Proprietário atual: "
                + (clubeTeste.getProprietario() == null
                ? "Banco"
                : clubeTeste.getProprietario().getNome()));

        System.out.println("Multiplicador atual: "
                + clubeTeste.getMultiplicador());

        // ======================================
        // TESTE DE TAXA DE MANDO
        // ======================================

        System.out.println("\n===== TESTE DE TAXA DE MANDO =====");

        Jogador proprietario = gerenciador.getJogadores().get(0);
        Jogador visitante = gerenciador.getJogadores().get(1);

        sistemaClubes.comprarClube(proprietario, clubeTeste);

        System.out.println("\nSaldo do visitante antes: R$ "
                + visitante.getSaldo());

        System.out.println("Saldo do proprietário antes: R$ "
                + proprietario.getSaldo());

        sistemaClubes.cobrarTaxaMando(visitante, clubeTeste);

        System.out.println("\nSaldo do visitante depois: R$ "
                + visitante.getSaldo());

        System.out.println("Saldo do proprietário depois: R$ "
                + proprietario.getSaldo());

        System.out.println("Multiplicador atual: "
                + clubeTeste.getMultiplicador());

        System.out.println("Total recebido em taxas: R$ "
                + proprietario.getTotalTaxasRecebidas());

        // ======================================
        // TESTE DE FOLHA SALARIAL
        // ======================================

        System.out.println("\n===== TESTE DE FOLHA SALARIAL =====");

        System.out.println("Saldo antes da folha: R$ "
                + proprietario.getSaldo());

        sistemaClubes.pagarFolhaSalarial(proprietario);

        System.out.println("Saldo depois da folha: R$ "
                + proprietario.getSaldo());

        // ======================================
        // TESTE DE PREMIAÇÃO DE TÍTULOS
        // ======================================

        System.out.println("\n===== TESTE DE PREMIAÇÃO DE TÍTULOS =====");

        System.out.println("Saldo antes da premiação: R$ "
                + proprietario.getSaldo());

        sistemaClubes.pagarPremiacaoTitulos(proprietario);

        System.out.println("Saldo depois da premiação: R$ "
                + proprietario.getSaldo());

        // ======================================
        // TABULEIRO REVERSO
        // ======================================

        System.out.println("\n===== TABULEIRO REVERSO =====");

        tabuleiro.exibirTabuleiroReverso();

        System.out.println("Total de casas: " + tabuleiro.getQuantidade());

        // ======================================
        // TESTE DE MOVIMENTAÇÃO
        // ======================================

        System.out.println("\n===== TESTE DE MOVIMENTAÇÃO =====");

        Movimentacao movimentacao = new Movimentacao();

        jogadorTeste.setPosicaoAtual(tabuleiro.getInicio());

        System.out.println("Posição inicial: "
                + jogadorTeste.getPosicaoAtual().getNome());

        movimentacao.avancar(jogadorTeste, 2);

        System.out.println("Após avançar 2 casas: "
                + jogadorTeste.getPosicaoAtual().getNome());

        movimentacao.retroceder(jogadorTeste, 1);

        System.out.println("Após retroceder 1 casa: "
                + jogadorTeste.getPosicaoAtual().getNome());

        // ======================================
        // TESTE DE DADOS
        // ======================================

        System.out.println("\n===== TESTE DE DADOS =====");

        Dados dados = new Dados();

        int resultadoDados = dados.lancarDados();

        System.out.println("O jogador avançará "
                + resultadoDados + " casas.");

        movimentacao.avancar(jogadorTeste, resultadoDados);

        System.out.println("Nova posição: "
                + jogadorTeste.getPosicaoAtual().getNome());

        // ======================================
        // TESTE DA PILHA DE CARTAS
        // ======================================

        System.out.println("\n===== TESTE DA PILHA DE CARTAS =====");

        PilhaCartas pilha = new PilhaCartas();

        pilha.empilhar(new Carta("Vitória no campeonato!", 50000, 0));
        pilha.empilhar(new Carta("Pague uma multa.", -30000, 0));
        pilha.empilhar(new Carta("Avance duas casas.", 0, 2));

        System.out.println("Quantidade de cartas: "
                + pilha.getQuantidade());

        while (!pilha.estaVazia()) {

            Carta carta = pilha.desempilhar();

            carta.exibirCarta();
        }

        // ======================================
        // CADASTRO DAS 12 CARTAS DO BARALHO
        // ======================================

        System.out.println("\n===== TESTE DO BARALHO =====");

        Baralho baralho = new Baralho();

        // Cartas de ganho financeiro
        baralho.adicionarCarta(
                new Carta("Vitória no campeonato!", 50000, 0));

        baralho.adicionarCarta(
                new Carta("Patrocínio especial!", 80000, 0));

        baralho.adicionarCarta(
                new Carta("Bônus da diretoria!", 30000, 0));

        // Cartas de avanço
        baralho.adicionarCarta(
                new Carta("Avance duas casas.", 0, 2));

        baralho.adicionarCarta(
                new Carta("Avance três casas.", 0, 3));

        baralho.adicionarCarta(
                new Carta("Avance uma casa.", 0, 1));

        // Cartas de perda financeira
        baralho.adicionarCarta(
                new Carta("Pague uma multa.", -30000, 0));

        baralho.adicionarCarta(
                new Carta("Despesas inesperadas.", -50000, 0));

        baralho.adicionarCarta(
                new Carta("Multa por indisciplina.", -20000, 0));

        // Cartas de retrocesso
        baralho.adicionarCarta(
                new Carta("Retroceda duas casas.", 0, -2));

        baralho.adicionarCarta(
                new Carta("Retroceda três casas.", 0, -3));

        baralho.adicionarCarta(
                new Carta("Retroceda uma casa.", 0, -1));

        System.out.println("Cartas disponíveis: "
                + baralho.quantidadeCartas());

        // ======================================
        // TESTE DE COMPRA E DESCARTE
        // ======================================

        for (int i = 0; i < 3; i++) {

            Carta carta = baralho.comprarCarta();

            if (carta != null) {

                System.out.println("Comprada: "
                        + carta.getDescricao());

                baralho.descartarCarta(carta);
            }
        }

        System.out.println("Cartas no descarte: "
                + baralho.quantidadeDescarte());

        System.out.println("\nTentando comprar outra carta...");

        Carta novaCarta = baralho.comprarCarta();

        if (novaCarta != null) {

            System.out.println("Nova carta: "
                    + novaCarta.getDescricao());

            baralho.descartarCarta(novaCarta);
        }

        System.out.println("Cartas disponíveis: "
                + baralho.quantidadeCartas());

        System.out.println("Cartas no descarte: "
                + baralho.quantidadeDescarte());

        // ======================================
        // TESTE DO SISTEMA DE CARTAS
        // ======================================

        System.out.println("\n===== TESTE DO SISTEMA DE CARTAS =====");

        SistemaCartas sistemaCartas = new SistemaCartas(
                baralho, movimentacao);

        jogadorTeste.setPosicaoAtual(tabuleiro.getInicio());

        System.out.println("Saldo antes da carta: R$ "
                + jogadorTeste.getSaldo());

        System.out.println("Posição antes da carta: "
                + jogadorTeste.getPosicaoAtual().getNome());

        sistemaCartas.executarCarta(jogadorTeste, tabuleiro);

        System.out.println("Saldo depois da carta: R$ "
                + jogadorTeste.getSaldo());

        System.out.println("Posição depois da carta: "
                + jogadorTeste.getPosicaoAtual().getNome());

        System.out.println("Cartas disponíveis: "
                + baralho.quantidadeCartas());

        System.out.println("Cartas no descarte: "
                + baralho.quantidadeDescarte());

        // ======================================
        // TESTE DO HISTÓRICO
        // ======================================

        System.out.println("\n===== TESTE DO HISTÓRICO =====");

        FilaHistorico historico = new FilaHistorico();

        for (int i = 1; i <= 12; i++) {

            RegistroHistorico registro = new RegistroHistorico(
                    i,
                    "Gabriel",
                    7,
                    "Grêmio",
                    "Teste da rodada " + i
            );

            historico.adicionar(registro);
        }

        System.out.println("Quantidade de registros: "
                + historico.getQuantidade());

        historico.exibirHistorico();

        // ======================================
        // TESTE DE VENDA OBRIGATÓRIA
        // ======================================

        System.out.println("\n===== TESTE DE VENDA OBRIGATÓRIA =====");

        Jogador jogadorTesteDivida = new Jogador(
                "Teste Venda Obrigatória", 500000);

        Clube clubeBaratoDivida = new Clube(
                "Clube Pequeno", 100000, 10000);

        Clube clubeCaroDivida = new Clube(
                "Clube Grande", 300000, 30000);

        SistemaClubes sistemaClubesDivida = new SistemaClubes();

        sistemaClubesDivida.comprarClube(
                jogadorTesteDivida, clubeBaratoDivida);

        sistemaClubesDivida.comprarClube(
                jogadorTesteDivida, clubeCaroDivida);

        SistemaPagamentos pagamentosDivida = new SistemaPagamentos();

        System.out.println("Saldo antes da dívida: R$ "
                + jogadorTesteDivida.getSaldo());

        pagamentosDivida.pagarDivida(
                jogadorTesteDivida, 150000, null);

        System.out.println("Saldo depois da dívida: R$ "
                + jogadorTesteDivida.getSaldo());

        System.out.println("Clubes restantes: "
                + jogadorTesteDivida.getQuantidadeClubes());

        System.out.println("Jogador ativo: "
                + jogadorTesteDivida.isAtivo());

        // ======================================
        // TESTE DE FALÊNCIA
        // ======================================

        System.out.println("\n===== TESTE DE FALÊNCIA =====");

        Jogador jogadorFalido = new Jogador(
                "Jogador Falido", 500000);

        Jogador jogadorCredor = new Jogador(
                "Credor", 100000);

        Clube clubeFalido1 = new Clube(
                "Clube Falido 1", 100000, 10000);

        Clube clubeFalido2 = new Clube(
                "Clube Falido 2", 200000, 20000);

        SistemaClubes sistemaClubesFalencia = new SistemaClubes();

        sistemaClubesFalencia.comprarClube(
                jogadorFalido, clubeFalido1);

        sistemaClubesFalencia.comprarClube(
                jogadorFalido, clubeFalido2);

        SistemaPagamentos pagamentosFalencia = new SistemaPagamentos();

        System.out.println("Saldo antes da dívida: R$ "
                + jogadorFalido.getSaldo());

        pagamentosFalencia.pagarDivida(
                jogadorFalido, 400000, jogadorCredor);

        System.out.println("Saldo final do jogador: R$ "
                + jogadorFalido.getSaldo());

        System.out.println("Saldo do credor: R$ "
                + jogadorCredor.getSaldo());

        System.out.println("Clubes restantes: "
                + jogadorFalido.getQuantidadeClubes());

        System.out.println("Jogador ativo: "
                + jogadorFalido.isAtivo());

        System.out.println("Proprietário do primeiro clube: "
                + (clubeFalido1.getProprietario() == null
                ? "Banco"
                : clubeFalido1.getProprietario().getNome()));

        // ======================================
        // FINAL DOS TESTES
        // ======================================

        System.out.println("\n======================================");
        System.out.println("       FIM DOS TESTES DO SISTEMA");
        System.out.println("======================================");
        iniciarJogo();
    }

    // Inicializa uma partida completa
    private static void iniciarJogo() {

        System.out.println("\n===== PREPARANDO PARTIDA =====");

        GerenciadorCadastro gerenciador = new GerenciadorCadastro();

        // Cadastro dos jogadores
        gerenciador.cadastrarJogador("Gabriel", 1000000);
        gerenciador.cadastrarJogador("Jogador 2", 1000000);

        // Cadastro dos 10 clubes
        gerenciador.cadastrarClube("Grêmio", 600000, 60000);
        gerenciador.cadastrarClube("Internacional", 650000, 65000);
        gerenciador.cadastrarClube("Flamengo", 700000, 70000);
        gerenciador.cadastrarClube("Palmeiras", 680000, 68000);
        gerenciador.cadastrarClube("Corinthians", 550000, 55000);
        gerenciador.cadastrarClube("São Paulo", 620000, 62000);
        gerenciador.cadastrarClube("Santos", 500000, 50000);
        gerenciador.cadastrarClube("Cruzeiro", 480000, 48000);
        gerenciador.cadastrarClube("Atlético-MG", 580000, 58000);
        gerenciador.cadastrarClube("Botafogo", 530000, 53000);

        // Montagem do tabuleiro
        Tabuleiro tabuleiro = new Tabuleiro();
        tabuleiro.montarTabuleiro(gerenciador.getClubes());

        // Movimentação e dados: permite repetir cenários usando uma semente.
        Movimentacao movimentacao = new Movimentacao();
        java.util.Scanner entrada = new java.util.Scanner(System.in);
        System.out.println("\n===== CONFIGURAÇÃO DOS DADOS =====");
        System.out.println("1 - Aleatório");
        System.out.println("2 - Definir semente para testes");
        int opcaoSemente = 0;
        while (opcaoSemente != 1 && opcaoSemente != 2) {
            System.out.print("Escolha: ");
            if (entrada.hasNextInt()) {
                opcaoSemente = entrada.nextInt();
            } else {
                entrada.nextLine();
            }
        }
        Dados dados;
        if (opcaoSemente == 2) {
            System.out.print("Informe a semente numérica: ");
            while (!entrada.hasNextLong()) {
                System.out.print("Digite uma semente numérica: ");
                entrada.nextLine();
            }
            dados = new Dados(entrada.nextLong());
        } else {
            dados = new Dados();
        }
        entrada.nextLine();

        // Preparação das cartas
        Baralho baralho = new Baralho();

        baralho.adicionarCarta(new Carta("Vitória no campeonato!", 50000, 0));
        baralho.adicionarCarta(new Carta("Patrocínio especial!", 80000, 0));
        baralho.adicionarCarta(new Carta("Bônus da diretoria!", 30000, 0));
        baralho.adicionarCarta(new Carta("Avance duas casas.", 0, 2));
        baralho.adicionarCarta(new Carta("Avance três casas.", 0, 3));
        baralho.adicionarCarta(new Carta("Avance uma casa.", 0, 1));

        baralho.adicionarCarta(new Carta("Pague uma multa.", -30000, 0));
        baralho.adicionarCarta(new Carta("Despesas inesperadas.", -50000, 0));
        baralho.adicionarCarta(new Carta("Multa por indisciplina.", -20000, 0));
        baralho.adicionarCarta(new Carta("Retroceda duas casas.", 0, -2));
        baralho.adicionarCarta(new Carta("Retroceda três casas.", 0, -3));
        baralho.adicionarCarta(new Carta("Retroceda uma casa.", 0, -1));

        // Sistemas do jogo
        SistemaClubes sistemaClubes = new SistemaClubes();
        SistemaCartas sistemaCartas = new SistemaCartas(baralho, movimentacao);
        FilaHistorico historico = new FilaHistorico();

        SistemaPartida partida = new SistemaPartida(
                gerenciador,
                tabuleiro,
                dados,
                movimentacao,
                sistemaClubes,
                sistemaCartas,
                historico,
                entrada
        );

        // Exibe o tabuleiro
        tabuleiro.exibirTabuleiro();

        // Inicia a partida
        partida.iniciarPartida();
    }
}
