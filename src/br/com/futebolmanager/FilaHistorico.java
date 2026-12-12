package br.com.futebolmanager;

public class FilaHistorico {

    private class No {

        private RegistroHistorico registro;
        private No proximo;

        public No(RegistroHistorico registro) {
            this.registro = registro;
            this.proximo = null;
        }
    }

    private No inicio;
    private No fim;
    private int quantidade;
    private int capacidade;

    public FilaHistorico() {
        this.inicio = null;
        this.fim = null;
        this.quantidade = 0;
        this.capacidade = 10;
    }

    // Adiciona um registro ao final da fila
    public void adicionar(RegistroHistorico registro) {

        No novoNo = new No(registro);

        if (inicio == null) {
            inicio = novoNo;
            fim = novoNo;
        } else {
            fim.proximo = novoNo;
            fim = novoNo;
        }

        quantidade++;

        // Remove o registro mais antigo se ultrapassar a capacidade
        if (quantidade > capacidade) {
            removerMaisAntigo();
        }
    }

    // Remove o primeiro registro da fila
    private void removerMaisAntigo() {

        if (inicio == null) {
            return;
        }

        inicio = inicio.proximo;
        quantidade--;

        if (inicio == null) {
            fim = null;
        }
    }

    // Exibe o histórico sem remover os registros
    public void exibirHistorico() {

        if (inicio == null) {
            System.out.println("Histórico vazio.");
            return;
        }

        No atual = inicio;

        while (atual != null) {
            atual.registro.exibir();
            atual = atual.proximo;
        }
    }

    public int getQuantidade() {
        return quantidade;
    }
}