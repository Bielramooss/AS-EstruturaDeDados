package br.com.futebolmanager;

public class Carta {

    private String descricao;
    private double valor;
    private int movimento;

    public Carta(String descricao, double valor, int movimento) {
        this.descricao = descricao;
        this.valor = valor;
        this.movimento = movimento;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValor() {
        return valor;
    }

    public int getMovimento() {
        return movimento;
    }

    public void exibirCarta() {
        System.out.println("Carta: " + descricao);
        System.out.println("Valor: R$ " + valor);
        System.out.println("Movimento: " + movimento + " casas");
    }
}