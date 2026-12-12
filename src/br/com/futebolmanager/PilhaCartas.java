package br.com.futebolmanager;

import java.util.ArrayList;

public class PilhaCartas {

    private class No {

        private Carta carta;
        private No proximo;

        public No(Carta carta) {
            this.carta = carta;
            this.proximo = null;
        }
    }

    private No topo;
    private int quantidade;

    public PilhaCartas() {
        topo = null;
        quantidade = 0;
    }

    // Insere uma carta no topo
    public void empilhar(Carta carta) {

        No novoNo = new No(carta);

        novoNo.proximo = topo;
        topo = novoNo;

        quantidade++;
    }

    // Retira e retorna a carta do topo
    public Carta desempilhar() {

        if (topo == null) {
            return null;
        }

        Carta cartaRetirada = topo.carta;

        topo = topo.proximo;

        quantidade--;

        return cartaRetirada;
    }

    public boolean estaVazia() {
        return topo == null;
    }

    public int getQuantidade() {
        return quantidade;
    }

    // Consulta a carta do topo sem retirá-la
    public Carta consultarTopo() {

        if (topo == null) {
            return null;
        }

        return topo.carta;
    }

    // Retorna as descrições sem alterar a pilha.
    public ArrayList<String> listarDescricoes() {
        ArrayList<String> descricoes = new ArrayList<>();
        No atual = topo;
        while (atual != null) {
            descricoes.add(atual.carta.getDescricao());
            atual = atual.proximo;
        }
        return descricoes;
    }

    // Retira uma carta específica pela descrição
    public Carta retirarCarta(String descricao) {

        No atual = topo;
        No anterior = null;

        while (atual != null) {

            if (atual.carta.getDescricao().equalsIgnoreCase(descricao)) {

                if (anterior == null) {
                    topo = atual.proximo;
                } else {
                    anterior.proximo = atual.proximo;
                }

                quantidade--;

                return atual.carta;
            }

            anterior = atual;
            atual = atual.proximo;
        }

        return null;
    }
}