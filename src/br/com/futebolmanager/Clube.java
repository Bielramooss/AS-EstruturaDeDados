
package br.com.futebolmanager;

public class Clube {

    // Informações do clube
    private String nome;
    private double valorAquisicao;
    private double taxaMando;

    // Controle de propriedade
    private Jogador proprietario;

    // Multiplicador da taxa de mando
    private double multiplicador;

    // Maior taxa de mando já cobrada pelo clube
    private double maiorTaxaCobrada;

    // Construtor
    public Clube(String nome, double valorAquisicao, double taxaMando) {
        this.nome = nome;
        this.valorAquisicao = valorAquisicao;
        this.taxaMando = taxaMando;
        this.proprietario = null;
        this.multiplicador = 1.0;
        this.maiorTaxaCobrada = 0.0;
    }

    // Retorna o nome do clube
    public String getNome() {
        return nome;
    }

    // Retorna o valor de aquisição
    public double getValorAquisicao() {
        return valorAquisicao;
    }

    // Retorna a taxa base de mando
    public double getTaxaMando() {
        return taxaMando;
    }

    // Retorna o proprietário
    public Jogador getProprietario() {
        return proprietario;
    }

    // Retorna o multiplicador
    public double getMultiplicador() {
        return multiplicador;
    }

    // Retorna a maior taxa já cobrada
    public double getMaiorTaxaCobrada() {
        return maiorTaxaCobrada;
    }

    // Registra uma nova maior taxa, se necessário
    public void registrarTaxaCobrada(double valor) {
        if (valor > maiorTaxaCobrada) {
            maiorTaxaCobrada = valor;
        }
    }

    // Verifica se o clube está disponível para compra
    public boolean estaDisponivel() {
        return proprietario == null;
    }

    // Define o proprietário do clube
    public void setProprietario(Jogador proprietario) {
        this.proprietario = proprietario;
    }

    // Aumenta o multiplicador em 0,1, até o limite de 2,0
    public void aumentarMultiplicador() {
        if (multiplicador < 2.0) {
            multiplicador += 0.1;

            // Evita pequenas imprecisões de casas decimais
            multiplicador = Math.round(multiplicador * 10.0) / 10.0;
        }
    }

    // Calcula a taxa de mando atual
    public double calcularTaxaMando() {
        double valor = taxaMando * multiplicador;

        // Arredonda o resultado para centavos
        return Math.round(valor * 100.0) / 100.0;
    }

    // Devolve o clube ao banco
    public void devolverAoBanco() {
        proprietario = null;
        multiplicador = 1.0;
    }

    // Exibe as informações do clube
    public void exibirInformacoes() {
        System.out.println("Clube: " + nome);
        System.out.println("Valor de aquisição: R$ " + valorAquisicao);
        System.out.println("Taxa de mando: R$ " + taxaMando);
        System.out.println("Multiplicador: " + multiplicador);

        if (proprietario == null) {
            System.out.println("Proprietário: Banco");
        } else {
            System.out.println("Proprietário: " + proprietario.getNome());
        }
    }

    // Atualiza o nome do clube
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Atualiza o valor de aquisição
    public void setValorAquisicao(double valorAquisicao) {
        this.valorAquisicao = valorAquisicao;
    }

    // Atualiza a taxa base de mando
    public void setTaxaMando(double taxaMando) {
        this.taxaMando = taxaMando;
    }


}
