# Futebol Manager

Projeto individual desenvolvido em Java para a disciplina de Estrutura de Dados do curso de Análise e Desenvolvimento de Sistemas.

## Como executar

1. Abra o projeto no IntelliJ IDEA.
2. Verifique se o projeto está configurado com JDK 17 ou superior.
3. Abra `src/br/com/futebolmanager/Main.java`.
4. Execute a classe `Main`.
5. O programa apresenta demonstrações das estruturas e dos sistemas, solicita a configuração dos dados e inicia uma partida com dois jogadores e dez clubes cadastrados.

## Regras e parâmetros principais

- Até 6 jogadores e 40 clubes cadastrados.
- Mínimo de 2 jogadores e 10 clubes para iniciar uma partida.
- Saldo inicial de R$ 1.000.000 por jogador.
- Patrocínio de R$ 100.000 ao completar uma volta, conforme as regras de movimentação.
- Limite de 60 rodadas.
- Histórico limitado aos 10 registros mais recentes.

## Modos de partida e testes

- **Modo normal:** dados aleatórios e decisão manual de compra de clubes.
- **Modo automático:** o computador compra um clube somente quando o saldo restante após a compra for superior a R$ 100.000 (10% do saldo inicial).
- **Modo teste:** permite informar os dois dados em cada turno e escolher uma carta disponível quando o jogador cair em Sorte ou Revés.
- **Semente dos dados:** antes da partida, é possível informar uma semente numérica para repetir sequências de lançamentos em testes. A opção aleatória mantém o comportamento normal.
- O cadastro inicial de demonstração carrega dois jogadores e dez clubes, atendendo ao mínimo necessário para iniciar.

## Validação realizada

- Execução pelo IntelliJ IDEA concluída sem erros, com `exit code 0`.
- Demonstrações das estruturas e dos sistemas executadas na inicialização.
- Modo de teste validado com semente numérica e lançamento manual dos dados.
- Seleção manual da carta **Retroceda uma casa**, com movimentação para a casa Flamengo.
- Histórico conferido: registrou a descrição da carta, o valor, o movimento e o destino final do jogador.

Esses testes registram os cenários efetivamente executados; não representam uma garantia de que todas as combinações possíveis do jogo foram testadas.

## Estruturas de dados

- **Lista duplamente encadeada circular:** utilizada para representar o tabuleiro.
- **Pilha encadeada:** utilizada para armazenar as cartas e o descarte.
- **Fila encadeada:** utilizada para manter o histórico recente da partida.
- **ArrayList:** utilizado como estrutura auxiliar para cadastros e operações de apoio, sem substituir as estruturas encadeadas exigidas.

## Organização das classes

- `Main`: inicialização, demonstrações e preparação da partida.
- `Jogador` e `Clube`: entidades principais do jogo.
- `GerenciadorCadastro`: cadastro e consulta de jogadores e clubes.
- `Casa` e `Tabuleiro`: representação do percurso.
- `Movimentacao` e `Dados`: deslocamento e lançamento dos dados.
- `Carta`, `PilhaCartas`, `Baralho` e `SistemaCartas`: cartas, pilhas e aplicação de efeitos.
- `SistemaClubes` e `SistemaPagamentos`: compra, venda, taxas, pagamentos e falência.
- `RegistroHistorico` e `FilaHistorico`: registro das ações recentes.
- `SistemaPartida`: fluxo de turnos, menu, estado atual e relatório final.

## Escopo

Esta entrega implementa o escopo individual do trabalho. Funcionalidades exclusivas do escopo em grupo e itens de bônus não fazem parte desta versão.

## Uso de ferramentas de IA

Ferramentas de IA foram utilizadas como apoio para revisar trechos de código, identificar possíveis problemas, esclarecer conceitos de Java e auxiliar na documentação. A implementação e a integração foram conferidas pelo acadêmico no IntelliJ IDEA, com os cenários de validação descritos acima.
