# Mercearia

Aplicação de console em Java que simula a compra em uma mercearia e calcula o total pelo preço unitário e pela quantidade de cada item. É o projeto final de um curso introdutório de Java, em desenvolvimento.

## Funcionalidades

- Menu com os comandos `iniciar` e `sair`
- Lista de 10 itens com preços
- Busca do item pelo nome, ignorando maiúsculas e minúsculas
- Cálculo do subtotal por quantidade
- Total da compra ao digitar `complete`
- Aviso para item inexistente ou quantidade não numérica

## Requisitos

- JDK (Java Development Kit) instalado

## Como executar

```bash
javac Mercearia.java
java Mercearia
```

## Exemplo de uso

1. Digite `iniciar` para ver a lista.
2. Digite `Arroz` e depois a quantidade `2`.
3. Digite `Leite` e depois a quantidade `1`.
4. Digite `complete` para ver o total: R$18,49 (o separador decimal depende do idioma do sistema).
5. Digite `sair` para encerrar.

Os nomes dos itens são digitados sem acentos (`Feijao`, `Cafe`, `Pao`).

## Conceitos praticados

Arrays, tipos de dados, `Scanner`, operações com strings, condicionais, loops `for` e `while` e tratamento de exceções.

## Progresso

- [x] Arrays de itens e preços
- [x] Scanner e loops de compra
- [x] Busca, preço, quantidade e total
- [ ] Métodos de busca, preço médio e filtro por preço
- [ ] Descontos
- [ ] Controle de estoque