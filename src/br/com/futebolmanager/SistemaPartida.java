package br.com.futebolmanager;
import java.util.Scanner;
import java.util.ArrayList;

public class SistemaPartida {

    private Scanner scanner;

    private GerenciadorCadastro gerenciador;
    private Tabuleiro tabuleiro;
    private Dados dados;
    private Movimentacao movimentacao;
    private SistemaClubes sistemaClubes;
    private SistemaCartas sistemaCartas;
    private FilaHistorico historico;

    private int rodadaAtual;
    private final int LIMITE_RODADAS = 60;

    private int indiceJogadorAtual;
    private boolean partidaIniciada;
    private boolean modoAutomatico;
    private boolean modoTeste;

    public SistemaPartida(GerenciadorCadastro gerenciador, Tabuleiro tabuleiro, Dados dados, Movimentacao movimentacao,
                          SistemaClubes sistemaClubes, SistemaCartas sistemaCartas, FilaHistorico historico) {
        this(gerenciador, tabuleiro, dados, movimentacao, sistemaClubes,
                sistemaCartas, historico, new Scanner(System.in));
    }

    public SistemaPartida(GerenciadorCadastro gerenciador, Tabuleiro tabuleiro, Dados dados, Movimentacao movimentacao,
                          SistemaClubes sistemaClubes, SistemaCartas sistemaCartas, FilaHistorico historico,
                          Scanner scanner) {

        this.scanner = scanner;
        this.gerenciador = gerenciador;
        this.tabuleiro = tabuleiro;
        this.dados = dados;
        this.movimentacao = movimentacao;
        this.sistemaClubes = sistemaClubes;
        this.sistemaCartas = sistemaCartas;
        this.historico = historico;

        this.rodadaAtual = 0;
        this.indiceJogadorAtual = 0;
        this.partidaIniciada = false;
    }

    public boolean validarInicioPartida() {

        if (!gerenciador.podeIniciarPartida()) {
            System.out.println("Não há jogadores ou clubes suficientes para iniciar.");
            System.out.println("É necessário ter pelo menos 2 jogadores e 10 clubes.");
            return false;
        }

        System.out.println("Todos os requisitos foram atendidos!");
        System.out.println("A partida pode começar.");

        return true;
    }

    private void posicionarJogadores() {

        Casa inicio = tabuleiro.getInicio();

        for (Jogador jogador : gerenciador.getJogadores()) {

            jogador.setPosicaoAtual(inicio);

            System.out.println(jogador.getNome() + " está na casa Início.");
        }
    }

    private boolean partidaEncerrada() {

        int jogadoresAtivos = 0;

        for (Jogador jogador : gerenciador.getJogadores()) {
            if (jogador.isAtivo()) {
                jogadoresAtivos++;
            }
        }

        // A partida termina se restar apenas um jogador ativo
        if (jogadoresAtivos <= 1) {
            return true;
        }

        // A partida termina após todos jogarem a última rodada
        return rodadaAtual >= LIMITE_RODADAS
                && indiceJogadorAtual >= gerenciador.getJogadores().size();
    }


    private Casa obterCasaAtual(Jogador jogador) {

        return jogador.getPosicaoAtual();

    }

    private String executarEfeitoCasa(Jogador jogador) {

        Casa casa = obterCasaAtual(jogador);

        if (casa == null) {
            return "Nenhum efeito executado.";
        }

        System.out.println("\n" + jogador.getNome()
                + " parou na casa: " + casa.getNome());

        if (casa.getClube() != null) {

            Clube clube = casa.getClube();
            boolean estavaDisponivel = clube.estaDisponivel();
            double saldoAntes = jogador.getSaldo();

            executarEfeitoClube(jogador, clube);

            if (estavaDisponivel && clube.getProprietario() == jogador) {
                return "Comprou o clube " + clube.getNome() + ".";
            }
            if (!estavaDisponivel && clube.getProprietario() != jogador
                    && jogador.getSaldo() < saldoAntes) {
                return "Pagou taxa de mando no clube " + clube.getNome() + ".";
            }
            if (clube.getProprietario() == jogador) {
                return "Visitou o próprio clube " + clube.getNome() + ".";
            }
            return "Visitou o clube " + clube.getNome() + " e não realizou compra.";

        } else {

            switch (casa.getNome()) {

                case "Início":
                    System.out.println("O jogador passou pelo Início.");
                    return "Passou pela casa Início.";

                case "Sorte ou Revés":

                    int movimentoCarta;
                    if (modoTeste) {
                        ArrayList<String> cartas = sistemaCartas.listarCartasDisponiveis();
                        if (cartas.isEmpty()) {
                            System.out.println("Não há cartas disponíveis.");
                            return "Não havia cartas disponíveis.";
                        }
                        System.out.println("Escolha uma carta para o teste:");
                        for (int i = 0; i < cartas.size(); i++) {
                            System.out.println((i + 1) + " - " + cartas.get(i));
                        }
                        int escolha = lerValorEntre("Número da carta: ", 1, cartas.size());
                        movimentoCarta = sistemaCartas.executarCartaManual(
                                jogador, tabuleiro, cartas.get(escolha - 1));
                    } else {
                        movimentoCarta = sistemaCartas.executarCarta(jogador, tabuleiro);
                    }

                    Carta cartaExecutada = sistemaCartas.getUltimaCartaExecutada();
                    if (cartaExecutada == null) {
                        return "Não foi possível comprar uma carta.";
                    }

                    if (jogador.isAtivo() && movimentoCarta != 0) {
                        executarEfeitoCasaSemCarta(jogador);
                    }

                    return "Carta: " + cartaExecutada.getDescricao()
                            + " (valor: R$ " + cartaExecutada.getValor()
                            + ", movimento: " + cartaExecutada.getMovimento() + " casas).";

                case "Folha Salarial":
                    sistemaClubes.pagarFolhaSalarial(jogador);
                    return "Passou pela Folha Salarial.";

                case "Premiação de Títulos":
                    sistemaClubes.pagarPremiacaoTitulos(jogador);
                    return "Recebeu a premiação de títulos.";

                default:
                    System.out.println("Casa sem efeito especial.");
                    return "Casa sem efeito especial.";
            }
        }
    }

    private void executarEfeitoCasaSemCarta(Jogador jogador) {

        Casa casa = obterCasaAtual(jogador);

        if (casa == null || jogador == null || !jogador.isAtivo()) {
            return;
        }

        System.out.println("\n" + jogador.getNome()
                + " parou na casa: " + casa.getNome());

        if (casa.getClube() != null) {

            executarEfeitoClube(jogador, casa.getClube());

        } else {

            switch (casa.getNome()) {

                case "Início":
                    System.out.println("O jogador chegou ao Início.");
                    break;

                case "Folha Salarial":
                    sistemaClubes.pagarFolhaSalarial(jogador);
                    break;

                case "Premiação de Títulos":
                    sistemaClubes.pagarPremiacaoTitulos(jogador);
                    break;

                case "Sorte ou Revés":
                    System.out.println("Não será retirada outra carta.");
                    break;

                default:
                    System.out.println("Casa sem efeito especial.");
            }
        }
    }

    private void executarTurno(Jogador jogador) {

        if (jogador == null || !jogador.isAtivo()) {
            return;
        }

        System.out.println("\n================================");
        System.out.println("VEZ DE: " + jogador.getNome());
        System.out.println("Saldo: R$ " + jogador.getSaldo());
        System.out.println("================================");

        if (modoTeste) {
            int dado1 = lerValorEntre("Informe o valor do dado 1 (1 a 6): ", 1, 6);
            int dado2 = lerValorEntre("Informe o valor do dado 2 (1 a 6): ", 1, 6);
            dados.definirResultadoManual(dado1, dado2);
        }

        int resultado = dados.lancarDados();

        System.out.println(jogador.getNome()
                + " avançou " + resultado + " casas.");

        double saldoAntes = jogador.getSaldo();

        movimentacao.avancar(jogador, resultado);

        String efeito = executarEfeitoCasa(jogador);

        Casa destinoFinal = obterCasaAtual(jogador);
        String nomeDestino = destinoFinal != null
                ? destinoFinal.getNome()
                : "Desconhecido";

        double saldoDepois = jogador.getSaldo();

        if (!jogador.isAtivo()) {
            efeito += " Jogador eliminado.";
        } else if (saldoDepois > saldoAntes) {
            efeito += " Saldo aumentou.";
        } else if (saldoDepois < saldoAntes) {
            efeito += " Saldo diminuiu.";
        }

        RegistroHistorico registro = new RegistroHistorico(
                rodadaAtual,
                jogador.getNome(),
                resultado,
                nomeDestino,
                efeito
        );

        historico.adicionar(registro);
    }


    private void jogarProximoTurno() {

        ArrayList<Jogador> jogadores = gerenciador.getJogadores();

        // Inicia a primeira rodada
        if (rodadaAtual == 0) {
            rodadaAtual = 1;
        }

        // Verifica se todos já jogaram
        if (indiceJogadorAtual >= jogadores.size()) {
            indiceJogadorAtual = 0;

            // Não ultrapassa o limite de rodadas
            if (rodadaAtual >= LIMITE_RODADAS) {
                return;
            }

            rodadaAtual++;
        }

        // Procura o próximo jogador ativo
        while (indiceJogadorAtual < jogadores.size()
                && !jogadores.get(indiceJogadorAtual).isAtivo()) {
            indiceJogadorAtual++;
        }

        // Se não houver mais jogadores ativos nesta rodada
        if (indiceJogadorAtual >= jogadores.size()) {
            indiceJogadorAtual = 0;

            if (rodadaAtual < LIMITE_RODADAS) {
                rodadaAtual++;
            }

            return;
        }

        Jogador jogador = jogadores.get(indiceJogadorAtual);

        executarTurno(jogador);

        indiceJogadorAtual++;
    }


    private void exibirEstadoAtual() {

        System.out.println("\n========== ESTADO DA PARTIDA ==========");
        System.out.println("Rodada atual: " + rodadaAtual);
        System.out.println("Limite de rodadas: " + LIMITE_RODADAS);

        System.out.println("\n========== JOGADORES ==========");

        for (Jogador jogador : gerenciador.getJogadores()) {

            System.out.println("\nJogador: " + jogador.getNome());
            System.out.println("Saldo: R$ " + jogador.getSaldo());
            System.out.println("Clubes: " + jogador.getClubesPossuidos().size());

            if (jogador.isAtivo()) {
                System.out.println("Situação: Ativo");
            } else {
                System.out.println("Situação: Eliminado");
            }
        }

        System.out.println("\n======================================");
    }


    private void executarRodada() {

        rodadaAtual++;

        System.out.println("\n\n================================");
        System.out.println("        RODADA " + rodadaAtual);
        System.out.println("================================");

        for (Jogador jogador : gerenciador.getJogadores()) {

            int jogadoresAtivos = 0;

            for (Jogador participante : gerenciador.getJogadores()) {
                if (participante.isAtivo()) {
                    jogadoresAtivos++;
                }
            }

            if (jogadoresAtivos <= 1) {
                break;
            }

            if (jogador.isAtivo()) {
                executarTurno(jogador);
            }
        }
    }

    public void iniciarPartida() {

        if (!validarInicioPartida()) {
            return;
        }

        configurarModoPartida();
        posicionarJogadores();
        partidaIniciada = true;

        System.out.println("\n================================");
        System.out.println("       FUTEBOL MANAGER");
        System.out.println("       PARTIDA INICIADA");
        System.out.println("================================");

        int opcao = 0;

        while (opcao != 4 && !partidaEncerrada()) {

            System.out.println("\n========== MENU DA PARTIDA ==========");
            System.out.println("1 - Jogar próximo turno");
            System.out.println("2 - Exibir histórico");
            System.out.println("3 - Exibir estado atual da partida");
            System.out.println("4 - Encerrar partida");
            System.out.print("Escolha uma opção: ");

            opcao = lerInteiro("Digite um número válido: ");

            switch (opcao) {
                case 1:
                    jogarProximoTurno();
                    break;

                case 2:
                    historico.exibirHistorico();
                    break;

                case 3:
                    exibirEstadoAtual();
                    break;

                case 4:
                    System.out.println("Encerrando partida...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        System.out.println("\n================================");
        System.out.println("        FIM DE PARTIDA");
        System.out.println("================================");

        System.out.println("Rodadas realizadas: " + rodadaAtual);

        System.out.println("\n===== HISTÓRICO DA PARTIDA =====");
        historico.exibirHistorico();

        exibirRelatorioFinal();
    }


    // Lê uma opção numérica sem encerrar o programa quando a entrada é inválida.
    private int lerInteiro(String mensagemErro) {
        while (!scanner.hasNextInt()) {
            System.out.print(mensagemErro);
            scanner.nextLine();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    private int lerValorEntre(String mensagem, int minimo, int maximo) {
        int valor;
        do {
            System.out.print(mensagem);
            valor = lerInteiro("Digite um número entre " + minimo + " e " + maximo + ": ");
            if (valor < minimo || valor > maximo) {
                System.out.println("Valor fora do intervalo permitido.");
            }
        } while (valor < minimo || valor > maximo);
        return valor;
    }

    private void configurarModoPartida() {
        System.out.println("\n===== CONFIGURAÇÃO DA PARTIDA =====");
        System.out.println("1 - Modo normal (decisões manuais e dados aleatórios)");
        System.out.println("2 - Modo automático (computador decide compras)");
        System.out.println("3 - Modo teste (informar manualmente os dados)");
        int opcao = lerValorEntre("Escolha o modo: ", 1, 3);
        modoAutomatico = opcao == 2;
        modoTeste = opcao == 3;
        if (modoAutomatico) {
            System.out.println("Modo automático ativado.");
        } else if (modoTeste) {
            System.out.println("Modo teste ativado. Os dados serão informados a cada turno.");
        } else {
            System.out.println("Modo normal ativado.");
        }
    }

    private void executarEfeitoClube(Jogador jogador, Clube clube) {

        if (clube == null || jogador == null || !jogador.isAtivo()) {
            return;
        }

        if (clube.estaDisponivel()) {

            System.out.println("\n===== CLUBE DISPONÍVEL =====");
            System.out.println("Clube: " + clube.getNome());
            System.out.println("Valor: R$ " + clube.getValorAquisicao());
            System.out.println("Seu saldo: R$ " + jogador.getSaldo());

            if (jogador.getSaldo() < clube.getValorAquisicao()) {
                System.out.println("Saldo insuficiente para comprar este clube.");
                return;
            }

            boolean comprar;
            if (modoAutomatico) {
                double saldoAposCompra = jogador.getSaldo() - clube.getValorAquisicao();
                comprar = saldoAposCompra > 100000;
                System.out.println("Decisão automática: "
                        + (comprar ? "comprar" : "não comprar") + ".");
            } else {
                System.out.println("Deseja comprar este clube?");
                System.out.println("1 - Sim");
                System.out.println("2 - Não");
                System.out.print("Escolha: ");
                comprar = lerValorEntre("Digite 1 para comprar ou 2 para não comprar: ", 1, 2) == 1;
            }

            if (comprar) {
                sistemaClubes.comprarClube(jogador, clube);
            } else {
                System.out.println("Você decidiu não comprar o clube.");
            }

        } else if (clube.getProprietario() != jogador) {

            sistemaClubes.cobrarTaxaMando(jogador, clube);

        } else {

            System.out.println("Este clube já pertence a você!");
        }
    }

    // Calcula o patrimônio do jogador
    private double calcularPatrimonio(Jogador jogador) {

        double patrimonio = jogador.getSaldo();

        for (Clube clube : jogador.getClubesPossuidos()) {
            patrimonio += clube.getValorAquisicao();
        }

        return patrimonio;
    }


    // Exibe a classificação final dos jogadores
    private void exibirRelatorioFinal() {

        ArrayList<Jogador> classificacao =
                new ArrayList<>(gerenciador.getJogadores());

        // Ordenação manual por patrimônio e saldo
        for (int i = 1; i < classificacao.size(); i++) {

            Jogador atual = classificacao.get(i);
            int j = i - 1;

            while (j >= 0) {

                Jogador anterior = classificacao.get(j);

                double patrimonioAnterior = calcularPatrimonio(anterior);
                double patrimonioAtual = calcularPatrimonio(atual);

                boolean deveTrocar =
                        patrimonioAnterior < patrimonioAtual ||
                                (patrimonioAnterior == patrimonioAtual &&
                                        anterior.getSaldo() < atual.getSaldo());

                if (!deveTrocar) {
                    break;
                }

                classificacao.set(j + 1, anterior);
                j--;
            }

            classificacao.set(j + 1, atual);
        }

        System.out.println("\n================================");
        System.out.println("       RELATÓRIO FINAL");
        System.out.println("================================");

        // Verifica se existe apenas um jogador ativo
        Jogador unicoAtivo = null;
        int quantidadeAtivos = 0;

        for (Jogador jogador : classificacao) {
            if (jogador.isAtivo()) {
                unicoAtivo = jogador;
                quantidadeAtivos++;
            }
        }

        // Identifica o campeão
        if (!classificacao.isEmpty()) {

            Jogador campeao;

            if (quantidadeAtivos == 1) {
                campeao = unicoAtivo;
            } else {
                campeao = classificacao.get(0);
            }

            System.out.println("\n================================");
            System.out.println("       CAMPEÃO DA PARTIDA");
            System.out.println("================================");
            System.out.println("Campeão: " + campeao.getNome());
            System.out.println("Patrimônio: R$ " + calcularPatrimonio(campeao));
            System.out.println("Saldo: R$ " + campeao.getSaldo());
        }

        // Exibe a classificação
        int posicao = 1;

        for (Jogador jogador : classificacao) {

            System.out.println("\n" + posicao + "º lugar: " + jogador.getNome());
            System.out.println("Patrimônio: R$ " + calcularPatrimonio(jogador));
            System.out.println("Saldo: R$ " + jogador.getSaldo());
            System.out.println("Clubes: " + jogador.getQuantidadeClubes());
            System.out.println("Temporadas concluídas: " + jogador.getTemporadasConcluidas());
            System.out.println("Taxas recebidas: R$ " + jogador.getTotalTaxasRecebidas());
            System.out.println("Maior taxa de mando paga: R$ " + jogador.getMaiorTaxaMandoPaga());

            System.out.println("Situação: " +
                    (jogador.isAtivo() ? "Ativo" : "Eliminado"));

            posicao++;
        }

        // Identifica quem mais recebeu taxas
        Jogador maiorRecebedor = null;

        for (Jogador jogador : classificacao) {

            if (jogador.getTotalTaxasRecebidas() > 0 &&
                    (maiorRecebedor == null ||
                            jogador.getTotalTaxasRecebidas() >
                                    maiorRecebedor.getTotalTaxasRecebidas())) {

                maiorRecebedor = jogador;
            }
        }

        // Identifica o clube com maior taxa cobrada
        Clube clubeMaiorTaxa = null;

        for (Clube clube : gerenciador.getClubes()) {

            if (clube.getMaiorTaxaCobrada() > 0 &&
                    (clubeMaiorTaxa == null ||
                            clube.getMaiorTaxaCobrada() >
                                    clubeMaiorTaxa.getMaiorTaxaCobrada())) {

                clubeMaiorTaxa = clube;
            }
        }

        // Exibe os destaques
        System.out.println("\n===== DESTAQUES DA PARTIDA =====");

        if (maiorRecebedor != null) {

            System.out.println("Maior recebedor de taxas: "
                    + maiorRecebedor.getNome());

            System.out.println("Total recebido: R$ "
                    + maiorRecebedor.getTotalTaxasRecebidas());

        } else {
            System.out.println("Nenhum jogador recebeu taxas de mando.");
        }

        if (clubeMaiorTaxa != null) {

            System.out.println("Clube com maior taxa de mando: "
                    + clubeMaiorTaxa.getNome());

            System.out.println("Maior taxa cobrada: R$ "
                    + clubeMaiorTaxa.getMaiorTaxaCobrada());

        } else {
            System.out.println("Nenhum clube cobrou taxa de mando.");
        }
    }



}