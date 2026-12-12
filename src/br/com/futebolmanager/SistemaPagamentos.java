
package br.com.futebolmanager;

import java.util.ArrayList;

public class SistemaPagamentos {

    public boolean pagarDivida(Jogador devedor, double valor, Jogador credor) {

        if (devedor == null || valor <= 0 || !devedor.isAtivo()) {
            return false;
        }

        // Primeiro tenta pagar com o saldo disponível
        if (devedor.getSaldo() >= valor) {

            devedor.retirarSaldo(valor);

            if (credor != null) {
                credor.adicionarSaldo(valor);
            }

            System.out.println(devedor.getNome()
                    + " pagou R$ " + valor);

            return true;
        }

        // Copia os clubes para organizar sem alterar a lista original
        ArrayList<Clube> clubesOrdenados =
                new ArrayList<>(devedor.getClubesPossuidos());

        // Ordenação manual: do clube mais barato para o mais caro
        for (int i = 1; i < clubesOrdenados.size(); i++) {

            Clube atual = clubesOrdenados.get(i);
            int j = i - 1;

            while (j >= 0 &&
                    clubesOrdenados.get(j).getValorAquisicao()
                            > atual.getValorAquisicao()) {

                clubesOrdenados.set(j + 1, clubesOrdenados.get(j));
                j--;
            }

            clubesOrdenados.set(j + 1, atual);
        }

        // Vende clubes até conseguir pagar a dívida
        SistemaClubes sistemaClubes = new SistemaClubes();

        for (Clube clube : clubesOrdenados) {

            if (devedor.getSaldo() >= valor) {
                break;
            }

            System.out.println("Venda obrigatória do clube: "
                    + clube.getNome());

            sistemaClubes.venderClube(devedor, clube);
        }

        // Verifica novamente se conseguiu pagar
        if (devedor.getSaldo() >= valor) {

            devedor.retirarSaldo(valor);

            if (credor != null) {
                credor.adicionarSaldo(valor);
            }

            System.out.println(devedor.getNome()
                    + " pagou a dívida após vender clubes.");

            return true;
        }

        // Não conseguiu pagar nem vendendo todos os clubes
        double restante = devedor.getSaldo();

        if (credor != null && restante > 0) {
            credor.adicionarSaldo(restante);
        }

        devedor.retirarSaldo(restante);
        devedor.eliminar();

        System.out.println(devedor.getNome()
                + " foi eliminado por falência!");

        return false;
    }
}
