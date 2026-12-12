package br.com.futebolmanager;

public class Casa {

    private String nome;
    private Casa proximo;
    private Casa anterior;
    private Clube clube;

    public Casa(String nome) {
        this.nome = nome;
        this.proximo = null;
        this.anterior = null;
    }

    public String getNome() {
        return nome;
    }

    public Casa getProximo() {
        return proximo;
    }

    public Casa getAnterior() {
        return anterior;
    }

    public void setProximo(Casa proximo) {
        this.proximo = proximo;
    }

    public void setAnterior(Casa anterior) {
        this.anterior = anterior;
    }

    public Clube getClube() {
        return clube;
    }

    public void setClube(Clube clube) {
        this.clube = clube;
    }
}
