package br.com.futebolmanager;

public class RegistroHistorico {

    private int rodada;
    private String nomeJogador;
    private int resultadoDados;
    private String destino;
    private String efeito;

    public RegistroHistorico(int rodada, String nomeJogador,
                             int resultadoDados, String destino, String efeito) {

        this.rodada = rodada;
        this.nomeJogador = nomeJogador;
        this.resultadoDados = resultadoDados;
        this.destino = destino;
        this.efeito = efeito;
    }

    public void exibir() {
        System.out.println("Rodada: " + rodada);
        System.out.println("Jogador: " + nomeJogador);
        System.out.println("Dados: " + resultadoDados);
        System.out.println("Destino: " + destino);
        System.out.println("Efeito: " + efeito);
        System.out.println("-----------------------------");
    }
}