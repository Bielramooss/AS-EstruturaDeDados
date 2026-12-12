package br.com.futebolmanager;
import java.util.ArrayList;
import java.util.Random;

public class Baralho {

    private PilhaCartas cartas;
    private PilhaCartas descarte;

    public Baralho() {
        cartas = new PilhaCartas();
        descarte = new PilhaCartas();
    }

    // Adiciona uma carta ao baralho
    public void adicionarCarta(Carta carta) {
        cartas.empilhar(carta);
    }

    // Compra uma carta do baralho
    public Carta comprarCarta() {

        // Se o baralho estiver vazio, tenta recuperar o descarte
        if (cartas.estaVazia()) {
            reporBaralho();
        }

        return cartas.desempilhar();
    }

    // Envia uma carta para o descarte
    public void descartarCarta(Carta carta) {
        descarte.empilhar(carta);
    }

    public int quantidadeCartas() {
        return cartas.getQuantidade();
    }

    public int quantidadeDescarte() {
        return descarte.getQuantidade();
    }

    public ArrayList<String> listarCartasDisponiveis() {
        if (cartas.estaVazia()) {
            reporBaralho();
        }
        return cartas.listarDescricoes();
    }

    public boolean baralhoVazio() {
        return cartas.estaVazia();
    }

    // Recupera e embaralha as cartas descartadas
    private void reporBaralho() {

        if (descarte.estaVazia()) {
            return;
        }

        ArrayList<Carta> cartasTemporarias = new ArrayList<>();

        // Retira todas as cartas do descarte
        while (!descarte.estaVazia()) {
            cartasTemporarias.add(descarte.desempilhar());
        }

        // Embaralhamento manual usando Fisher-Yates
        Random random = new Random();

        for (int i = cartasTemporarias.size() - 1; i > 0; i--) {

            int indiceAleatorio = random.nextInt(i + 1);

            Carta temporaria = cartasTemporarias.get(i);

            cartasTemporarias.set(i, cartasTemporarias.get(indiceAleatorio));

            cartasTemporarias.set(indiceAleatorio, temporaria);
        }

        // Devolve as cartas embaralhadas ao baralho
        for (Carta carta : cartasTemporarias) {
            cartas.empilhar(carta);
        }

        System.out.println("As cartas descartadas foram embaralhadas e reutilizadas!");
    }

    // Compra uma carta específica para utilização nos testes
    public Carta comprarCartaManual(String descricao) {

        Carta carta = cartas.retirarCarta(descricao);

        if (carta == null) {
            System.out.println("Carta não encontrada no baralho.");

            // Tenta recuperar as cartas descartadas
            if (cartas.estaVazia()) {
                reporBaralho();
                carta = cartas.retirarCarta(descricao);
            }
        }

        if (carta != null) {
            System.out.println("Carta selecionada manualmente:");
            carta.exibirCarta();
        }

        return carta;
    }
}