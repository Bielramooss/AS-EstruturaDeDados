package br.com.futebolmanager;

import java.util.Random;

public class Dados {

    private Random random;

    private Integer dado1Manual;
    private Integer dado2Manual;

    // Construtor para partidas normais
    public Dados() {
        random = new Random();
    }

    // Construtor para testes com semente definida
    public Dados(long semente) {
        random = new Random(semente);
    }

    // Define manualmente o resultado dos dados
    public void definirResultadoManual(int dado1, int dado2) {

        if (dado1 < 1 || dado1 > 6 || dado2 < 1 || dado2 > 6) {
            System.out.println("Os dados devem ter valores entre 1 e 6.");
            return;
        }

        dado1Manual = dado1;
        dado2Manual = dado2;
    }

    // Lança dois dados de seis lados
    public int lancarDados() {

        int dado1;
        int dado2;

        if (dado1Manual != null && dado2Manual != null) {

            dado1 = dado1Manual;
            dado2 = dado2Manual;

            // Limpa os valores para o próximo lançamento
            dado1Manual = null;
            dado2Manual = null;

        } else {

            dado1 = random.nextInt(6) + 1;
            dado2 = random.nextInt(6) + 1;
        }

        int resultado = dado1 + dado2;

        System.out.println("Dado 1: " + dado1);
        System.out.println("Dado 2: " + dado2);
        System.out.println("Total: " + resultado);

        return resultado;
    }
}