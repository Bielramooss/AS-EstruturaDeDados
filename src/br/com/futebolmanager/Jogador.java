package br.com.futebolmanager;
import java.util.ArrayList;

public class Jogador {

    // Informações básicas do jogador
    private String nome;
    private double saldo;
    private ArrayList<Clube> clubesPossuidos;

    // Informações sobre o andamento da partida
    private int temporadasConcluidas;
    private boolean ativo;
    private int voltasPendentes;

    // Total de taxas recebidas de outros jogadores
    private double totalTaxasRecebidas;


    // Maior taxa de mando paga pelo jogador
    private double maiorTaxaMandoPaga;

    private Casa posicaoAtual;

    // Construtor
    public Jogador(String nome, double saldoInicial) {
        this.nome = nome;
        this.saldo = saldoInicial;
        this.temporadasConcluidas = 0;
        this.ativo = true;
        this.voltasPendentes = 0;
        this.totalTaxasRecebidas = 0.0;
        this.maiorTaxaMandoPaga = 0.0;
        this.posicaoAtual = null;
        this.clubesPossuidos = new ArrayList<>();
    }

    // Retorna o nome do jogador
    public String getNome() {
        return nome;
    }

    // Retorna o saldo
    public double getSaldo() {
        return saldo;
    }

    // Retorna a quantidade de temporadas concluídas
    public int getTemporadasConcluidas() {
        return temporadasConcluidas;
    }

    // Verifica se o jogador continua ativo
    public boolean isAtivo() {
        return ativo;
    }

    // Retorna as voltas pendentes
    public int getVoltasPendentes() {
        return voltasPendentes;
    }

    // Retorna o total de taxas recebidas
    public double getTotalTaxasRecebidas() {
        return totalTaxasRecebidas;
    }

    // Adiciona dinheiro ao saldo
    public void adicionarSaldo(double valor) {
        saldo += valor;
    }

    // Retira dinheiro do saldo
    public void retirarSaldo(double valor) {
        saldo -= valor;
    }

    // Registra uma temporada concluída
    public void concluirTemporada() {
        temporadasConcluidas++;
    }

    // Registra uma volta pendente
    public void adicionarVoltaPendente() {
        voltasPendentes++;
    }

    // Remove uma volta pendente
    public void removerVoltaPendente() {
        if (voltasPendentes > 0) {
            voltasPendentes--;
        }
    }

    // Registra uma taxa recebida
    public void registrarTaxaRecebida(double valor) {
        totalTaxasRecebidas += valor;
    }

    // Registra a maior taxa de mando paga
    public void registrarTaxaMandoPaga(double valor) {
        if (valor > maiorTaxaMandoPaga) {
            maiorTaxaMandoPaga = valor;
        }
    }

    // Retorna a maior taxa de mando paga
    public double getMaiorTaxaMandoPaga() {
        return maiorTaxaMandoPaga;
    }

    // Elimina o jogador da partida
    public void eliminar() {
        ativo = false;
        saldo = 0.0;
    }

    // Atualiza o nome do jogador
    public void setNome(String nome) {
        this.nome = nome;
    }

    public Casa getPosicaoAtual() {
        return posicaoAtual;
    }

    public void setPosicaoAtual(Casa posicaoAtual) {
        this.posicaoAtual = posicaoAtual;
    }


    public ArrayList<Clube> getClubesPossuidos() {
        return clubesPossuidos;
    }

    public void adicionarClube(Clube clube) {
        if (clube != null && !clubesPossuidos.contains(clube)) {
            clubesPossuidos.add(clube);
        }
    }

    public void removerClube(Clube clube) {
        clubesPossuidos.remove(clube);
    }

    public int getQuantidadeClubes() {
        return clubesPossuidos.size();
    }

}
