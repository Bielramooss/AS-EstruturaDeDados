
package br.com.futebolmanager;
import java.util.Scanner;

public class SistemaClubes {

    private Scanner scanner = new Scanner(System.in);

    // Realiza a compra de um clube
    public boolean comprarClube(Jogador jogador, Clube clube) {

        if (jogador == null || clube == null) {
            System.out.println("Jogador ou clube inválido.");
            return false;
        }

        if (!jogador.isAtivo()) {
            System.out.println("Este jogador foi eliminado.");
            return false;
        }

        if (!clube.estaDisponivel()) {
            System.out.println("Este clube já possui proprietário.");
            return false;
        }

        double valor = clube.getValorAquisicao();

        if (jogador.getSaldo() < valor) {
            System.out.println("Saldo insuficiente para comprar este clube.");
            return false;
        }

        jogador.retirarSaldo(valor);
        clube.setProprietario(jogador);
        jogador.adicionarClube(clube);

        System.out.println("Clube " + clube.getNome()
                + " comprado por " + jogador.getNome() + "!");

        return true;
    }

    // Devolve um clube ao banco
    public boolean venderClube(Jogador jogador, Clube clube) {

        if (jogador == null || clube == null) {
            System.out.println("Jogador ou clube inválido.");
            return false;
        }

        if (clube.getProprietario() != jogador) {
            System.out.println("Este jogador não é o proprietário do clube.");
            return false;
        }

        double valorVenda = clube.getValorAquisicao() * 0.50;

        jogador.removerClube(clube);
        clube.devolverAoBanco();
        jogador.adicionarSaldo(valorVenda);

        System.out.println("Clube " + clube.getNome()
                + " vendido ao banco por R$ " + valorVenda);

        return true;
    }

    // Realiza a cobrança da taxa de mando de campo
    public boolean cobrarTaxaMando(Jogador visitante, Clube clube) {

        if (visitante == null || clube == null) {
            System.out.println("Jogador ou clube inválido.");
            return false;
        }

        if (!visitante.isAtivo()) {
            System.out.println("Jogador eliminado não pode pagar taxas.");
            return false;
        }

        if (clube.getProprietario() == visitante) {
            System.out.println("O jogador é o proprietário do clube. Não paga taxa.");
            return true;
        }

        if (clube.estaDisponivel()) {
            System.out.println("Clube pertence ao Banco. Nenhuma taxa cobrada.");
            return true;
        }

        // O multiplicador só aumenta quando existe proprietário e a taxa será cobrada.
        clube.aumentarMultiplicador();

        Jogador proprietario = clube.getProprietario();

        double valorTaxa = clube.calcularTaxaMando();

        // Registra a maior taxa de mando já cobrada pelo clube
        clube.registrarTaxaCobrada(valorTaxa);

        // Utiliza o sistema de pagamentos
        SistemaPagamentos pagamentos = new SistemaPagamentos();

        double saldoProprietarioAntes = proprietario.getSaldo();

        boolean pagamentoRealizado = pagamentos.pagarDivida(
                visitante, valorTaxa, proprietario
        );

        // Calcula quanto o proprietário realmente recebeu
        double valorRecebido = proprietario.getSaldo() - saldoProprietarioAntes;

        if (valorRecebido > 0) {
            proprietario.registrarTaxaRecebida(valorRecebido);
            visitante.registrarTaxaMandoPaga(valorRecebido);
        }

        if (!pagamentoRealizado) {
            return false;
        }

        System.out.println(visitante.getNome()
                + " pagou R$ " + valorTaxa
                + " de taxa de mando para " + proprietario.getNome() + ".");

        return true;
    }

    // Calcula e cobra a folha salarial do jogador
    public double pagarFolhaSalarial(Jogador jogador) {

        if (jogador == null || !jogador.isAtivo()) {
            System.out.println("Jogador inválido ou eliminado.");
            return 0;
        }

        double total = 0;

        for (Clube clube : jogador.getClubesPossuidos()) {
            total += clube.getValorAquisicao() * 0.01;
        }

        if (total == 0) {
            System.out.println("O jogador não possui clubes. Nenhuma folha salarial.");
            return 0;
        }

        // Utiliza o sistema de pagamentos para cobrar a folha
        SistemaPagamentos pagamentos = new SistemaPagamentos();

        pagamentos.pagarDivida(jogador, total, null);

        if (jogador.isAtivo()) {
            System.out.println(jogador.getNome()
                    + " pagou R$ " + total + " de folha salarial.");
        }

        return total;
    }

    // Calcula e paga a premiação de títulos
    public double pagarPremiacaoTitulos(Jogador jogador) {

        if (jogador == null || !jogador.isAtivo()) {
            System.out.println("Jogador inválido ou eliminado.");
            return 0;
        }

        double total = 0;

        for (Clube clube : jogador.getClubesPossuidos()) {
            total += clube.getValorAquisicao() * 0.02;
        }

        if (total == 0) {
            System.out.println("O jogador não possui clubes. Nenhuma premiação.");
            return 0;
        }

        jogador.adicionarSaldo(total);

        System.out.println(jogador.getNome()
                + " recebeu R$ " + total + " de premiação por títulos.");

        return total;
    }
}
