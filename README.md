# Futebol Manager

Projeto individual desenvolvido em Java para a disciplina de Estrutura de Dados do curso de Análise e Desenvolvimento de Sistemas.

## Como executar

1. Abra o projeto no IntelliJ IDEA.
2. Verifique se o projeto está configurado com JDK 17 ou superior.
3. Abra `src/br/com/futebolmanager/Main.java`.
4. Execute a classe `Main`.
5. O programa apresenta demonstrações das estruturas e dos sistemas e, em seguida, inicia uma partida com dois jogadores e dez clubes cadastrados.

## Regras e parâmetros principais

- Até 6 jogadores e 40 clubes cadastrados.
- Mínimo de 2 jogadores e 10 clubes para iniciar uma partida.
- Saldo inicial de R$ 1.000.000 por jogador.
- Patrocínio de R$ 100.000 ao completar uma volta, conforme as regras de movimentação.
- Limite de 60 rodadas.
- Histórico limitado aos 10 registros mais recentes.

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

Ferramentas de IA foram utilizadas como apoio para revisar trechos de código, identificar possíveis problemas, esclarecer conceitos de Java e auxiliar na documentação. A implementação, integração e validação final do projeto devem ser conferidas pelo acadêmico no ambiente IntelliJ IDEA.
