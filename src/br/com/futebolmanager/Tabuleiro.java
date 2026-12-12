package br.com.futebolmanager;
import java.util.ArrayList;

public class Tabuleiro {

    private Casa inicio;
    private int quantidade;

    public Tabuleiro() {
        this.inicio = null;
        this.quantidade = 0;
    }

    // Adiciona uma casa ao tabuleiro
    public void adicionarCasa(String nome) {

        Casa novaCasa = new Casa(nome);

        if (inicio == null) {

            inicio = novaCasa;

            novaCasa.setProximo(novaCasa);
            novaCasa.setAnterior(novaCasa);

        } else {

            Casa ultima = inicio.getAnterior();

            ultima.setProximo(novaCasa);
            novaCasa.setAnterior(ultima);

            novaCasa.setProximo(inicio);
            inicio.setAnterior(novaCasa);
        }

        quantidade++;
    }

    // Exibe todas as casas do tabuleiro
    public void exibirTabuleiro() {

        if (inicio == null) {
            System.out.println("O tabuleiro está vazio.");
            return;
        }

        Casa atual = inicio;

        do {
            System.out.println(atual.getNome());
            atual = atual.getProximo();

        } while (atual != inicio);
    }

    public Casa getInicio() {
        return inicio;
    }

    public int getQuantidade() {
        return quantidade;
    }

    // Exibe o tabuleiro no sentido contrário
    public void exibirTabuleiroReverso() {

        if (inicio == null) {
            System.out.println("O tabuleiro está vazio.");
            return;
        }

        Casa atual = inicio.getAnterior();

        do {
            System.out.println(atual.getNome());
            atual = atual.getAnterior();

        } while (atual != inicio.getAnterior());
    }


    public void montarTabuleiro(ArrayList<Clube> clubes) {

        // Quantidade de casas especiais
        final int TOTAL_ESPECIAIS = 4;

        // Quantidade total de casas
        int totalCasas = clubes.size() + TOTAL_ESPECIAIS;

        // Nomes das casas especiais
        String[] nomesEspeciais = {
                "Início",
                "Sorte ou Revés",
                "Folha Salarial",
                "Premiação de Títulos"
        };

        // Marca as posições das casas especiais
        boolean[] posicoesEspeciais = new boolean[totalCasas];

        for (int k = 0; k < TOTAL_ESPECIAIS; k++) {

            int posicao = (int) Math.round(
                    k * totalCasas / (double) TOTAL_ESPECIAIS
            );

            posicoesEspeciais[posicao] = true;
        }

        // Contador para percorrer os clubes cadastrados
        int indiceClube = 0;

        // Monta o tabuleiro na ordem correta
        for (int i = 0; i < totalCasas; i++) {

            if (posicoesEspeciais[i]) {

                // Adiciona uma casa especial
                int indiceEspecial = 0;

                for (int k = 0; k < TOTAL_ESPECIAIS; k++) {

                    int posicaoEspecial = (int) Math.round(
                            k * totalCasas / (double) TOTAL_ESPECIAIS
                    );

                    if (posicaoEspecial == i) {
                        indiceEspecial = k;
                        break;
                    }
                }

                adicionarCasa(nomesEspeciais[indiceEspecial]);

            } else {

                // Adiciona o próximo clube cadastrado
                adicionarCasa(clubes.get(indiceClube));

                indiceClube++;
            }
        }
    }


    public void adicionarCasa(Clube clube) {

        Casa novaCasa = new Casa(clube.getNome());

        // Vincula o objeto Clube à casa
        novaCasa.setClube(clube);

        // Se o tabuleiro estiver vazio
        if (inicio == null) {

            inicio = novaCasa;
            novaCasa.setProximo(novaCasa);
            novaCasa.setAnterior(novaCasa);

        } else {

            Casa ultima = inicio.getAnterior();

            ultima.setProximo(novaCasa);
            novaCasa.setAnterior(ultima);

            novaCasa.setProximo(inicio);
            inicio.setAnterior(novaCasa);
        }

        quantidade++;
    }


}