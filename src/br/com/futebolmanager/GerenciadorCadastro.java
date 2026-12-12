
package br.com.futebolmanager;

import java.util.ArrayList;

public class GerenciadorCadastro {

    // Listas que armazenam os jogadores e clubes cadastrados
    private ArrayList<Jogador> jogadores;
    private ArrayList<Clube> clubes;

    // Limites definidos pelo trabalho
    private static final int MAX_JOGADORES = 6;
    private static final int MAX_CLUBES = 40;

    // Construtor
    public GerenciadorCadastro() {
        jogadores = new ArrayList<>();
        clubes = new ArrayList<>();
    }

    // Cadastra um jogador
    public boolean cadastrarJogador(String nome, double saldoInicial) {

        if (jogadores.size() >= MAX_JOGADORES) {
            System.out.println("Limite de jogadores atingido!");
            return false;
        }

        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("O nome do jogador é obrigatório!");
            return false;
        }

        if (saldoInicial <= 0) {
            System.out.println("O saldo inicial deve ser positivo!");
            return false;
        }

        for (Jogador jogador : jogadores) {
            if (jogador.getNome().equalsIgnoreCase(nome.trim())) {
                System.out.println("Já existe um jogador com esse nome!");
                return false;
            }
        }

        jogadores.add(new Jogador(nome.trim(), saldoInicial));

        System.out.println("Jogador cadastrado com sucesso!");
        return true;
    }

    // Cadastra um clube
    public boolean cadastrarClube(String nome, double valorAquisicao,
                                  double taxaMando) {

        if (clubes.size() >= MAX_CLUBES) {
            System.out.println("Limite de clubes atingido!");
            return false;
        }

        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("O nome do clube é obrigatório!");
            return false;
        }

        if (valorAquisicao <= 0 || taxaMando <= 0) {
            System.out.println("Os valores devem ser positivos!");
            return false;
        }

        for (Clube clube : clubes) {
            if (clube.getNome().equalsIgnoreCase(nome.trim())) {
                System.out.println("Já existe um clube com esse nome!");
                return false;
            }
        }

        clubes.add(new Clube(nome.trim(), valorAquisicao, taxaMando));

        System.out.println("Clube cadastrado com sucesso!");
        return true;
    }

    // Lista os jogadores
    public void listarJogadores() {

        System.out.println("\n===== JOGADORES CADASTRADOS =====");

        if (jogadores.isEmpty()) {
            System.out.println("Nenhum jogador cadastrado.");
            return;
        }

        for (Jogador jogador : jogadores) {
            System.out.println("Nome: " + jogador.getNome());
            System.out.println("Saldo: R$ " + jogador.getSaldo());
            System.out.println("-----------------------------");
        }
    }

    // Lista os clubes
    public void listarClubes() {

        System.out.println("\n===== CLUBES CADASTRADOS =====");

        if (clubes.isEmpty()) {
            System.out.println("Nenhum clube cadastrado.");
            return;
        }

        for (Clube clube : clubes) {
            clube.exibirInformacoes();
            System.out.println("-----------------------------");
        }
    }

    // Retorna a quantidade de jogadores
    public int quantidadeJogadores() {
        return jogadores.size();
    }

    // Retorna a quantidade de clubes
    public int quantidadeClubes() {
        return clubes.size();
    }

    // Verifica se existem jogadores e clubes suficientes
    public boolean podeIniciarPartida() {
        return jogadores.size() >= 2 && clubes.size() >= 10;
    }


    // Atualiza o nome de um jogador
    public boolean atualizarJogador(String nomeAtual, String novoNome) {

        if (novoNome == null || novoNome.trim().isEmpty()) {
            System.out.println("O novo nome é obrigatório!");
            return false;
        }

        for (Jogador jogador : jogadores) {

            if (jogador.getNome().equalsIgnoreCase(nomeAtual)) {

                for (Jogador outro : jogadores) {
                    if (outro != jogador &&
                            outro.getNome().equalsIgnoreCase(novoNome.trim())) {

                        System.out.println("Esse nome já está cadastrado!");
                        return false;
                    }
                }

                jogador.setNome(novoNome.trim());
                System.out.println("Jogador atualizado!");
                return true;
            }
        }

        System.out.println("Jogador não encontrado!");
        return false;
    }

    // Remove um jogador pelo nome
    public boolean removerJogador(String nome) {

        for (int i = 0; i < jogadores.size(); i++) {

            if (jogadores.get(i).getNome().equalsIgnoreCase(nome)) {
                jogadores.remove(i);
                System.out.println("Jogador removido!");
                return true;
            }
        }

        System.out.println("Jogador não encontrado!");
        return false;
    }

    // Atualiza os dados de um clube
    public boolean atualizarClube(String nomeAtual, String novoNome,
                                  double novoValor, double novaTaxa) {

        if (novoNome == null || novoNome.trim().isEmpty()
                || novoValor <= 0 || novaTaxa <= 0) {
            System.out.println("Dados inválidos!");
            return false;
        }

        for (Clube clube : clubes) {

            if (clube.getNome().equalsIgnoreCase(nomeAtual)) {

                for (Clube outro : clubes) {
                    if (outro != clube &&
                            outro.getNome().equalsIgnoreCase(novoNome.trim())) {

                        System.out.println("Esse clube já está cadastrado!");
                        return false;
                    }
                }

                clube.setNome(novoNome.trim());
                clube.setValorAquisicao(novoValor);
                clube.setTaxaMando(novaTaxa);

                System.out.println("Clube atualizado!");
                return true;
            }
        }

        System.out.println("Clube não encontrado!");
        return false;
    }

    // Remove um clube pelo nome
    public boolean removerClube(String nome) {

        for (int i = 0; i < clubes.size(); i++) {

            if (clubes.get(i).getNome().equalsIgnoreCase(nome)) {
                clubes.remove(i);
                System.out.println("Clube removido!");
                return true;
            }
        }

        System.out.println("Clube não encontrado!");
        return false;
    }

    public ArrayList<Clube> getClubes() {
        return clubes;
    }

    public ArrayList<Jogador> getJogadores() {
        return jogadores;
    }


}
