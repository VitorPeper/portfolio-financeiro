# Portfólio Financeiro

Aplicação de console em Java para controle de uma carteira de investimentos: cadastro de ativos, listagem e cálculo de resultados.

## Funcionalidades

- Cadastro de ativos (nome, tipo, quantidade, preço de compra e preço atual)
- Listagem da carteira
- Cálculo de resultado por ativo e total investido
- Persistência dos dados em arquivo `.properties`

## Tecnologias

- Java (orientação a objetos)
- Leitura e escrita de arquivos `.properties`
- Eclipse IDE

## Estrutura

    src/
      module-info.java
      portifolio/financeiro/
        Ativo.java      — representa um ativo da carteira
        Carteira.java   — regras da carteira e cálculo de resultados
        Menu.java       — menu do console
        Main.java       — ponto de entrada
        Teste.java      — testes manuais

## Como executar

1. Abra o projeto no Eclipse
2. Rode a classe `Main.java` como Java Application
3. O menu aparece no console
