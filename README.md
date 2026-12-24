# Desafio: Controle de Carro em Java

Programa de console que simula o controle de um carro. O usuário escolhe as ações em um menu interativo, e o carro só obedece quando as regras de ignição, marcha e velocidade permitem.

Exercício de lógica e orientação a objetos proposto em um bootcamp de Java da DIO.

## Funcionalidades

| Opção | Ação |
|---|---|
| 1 | Ligar o carro |
| 2 | Desligar o carro |
| 3 | Acelerar |
| 4 | Diminuir a velocidade |
| 5 | Virar para a esquerda ou para a direita |
| 6 | Verificar a velocidade |
| 7 | Trocar a marcha |
| 9 | Sair |

## Regras implementadas

- O carro começa desligado, em ponto morto e com velocidade 0.
- Com o carro desligado, acelerar, reduzir, virar e trocar a marcha são recusados.
- Cada aceleração aumenta 1 km/h, até o máximo de 120 km/h.
- Cada redução diminui 1 km/h, até o mínimo de 0 km/h.
- São 6 marchas, além do ponto morto, e não é possível pular marcha.
- Em ponto morto o carro não acelera.
- O carro só pode ser desligado em ponto morto e com velocidade 0.
- Só é possível virar com velocidade entre 1 e 40 km/h.

### Velocidade de cada marcha

| Marcha | Faixa do enunciado | Faixa aceita para engatar |
|---|---|---|
| Ponto morto | carro parado | 0 km/h |
| 1ª | 0 a 20 km/h | 0 a 20 km/h |
| 2ª | 21 a 40 km/h | 20 a 40 km/h |
| 3ª | 41 a 60 km/h | 40 a 60 km/h |
| 4ª | 61 a 80 km/h | 60 a 80 km/h |
| 5ª | 81 a 100 km/h | 80 a 100 km/h |
| 6ª | 101 a 120 km/h | 100 a 120 km/h |

## Decisões de implementação

O enunciado deixava alguns pontos em aberto. As escolhas feitas foram estas:

**Tolerância de 1 km/h na troca de marcha.** Pelo enunciado, a 1ª marcha vai até 20 km/h e a 2ª começa em 21. Seguindo isso ao pé da letra, o carro nunca conseguiria trocar de marcha: não pode passar de 20 na 1ª, e a 20 ainda não estaria na faixa da 2ª. Por isso cada marcha aceita ser engatada 1 km/h abaixo da sua faixa. O carro chega a 20 na 1ª, engata a 2ª e segue para 21. Na redução vale o caminho inverso.

**Teto e piso calculados.** O limite superior de cada marcha é `marcha * 20` e o inferior é `(marcha - 1) * 20`. Uma única comparação serve para as seis marchas, sem repetir uma condição para cada uma.

**Pulo de marcha impedido pelas faixas.** Como cada velocidade só é aceita por, no máximo, duas marchas vizinhas, a própria verificação da velocidade impede a troca para uma marcha distante.

**Ponto morto só com o carro parado.** Para chegar ao ponto morto é preciso reduzir até 0 km/h na 1ª marcha.

**Aceleração e redução em lote.** O carro sempre muda de 1 em 1 km/h, mas o menu pergunta quantos km/h o usuário quer aumentar ou reduzir e repete a ação. A repetição é interrompida na primeira recusa do carro, e a mensagem de aviso aparece uma única vez.

## Estrutura

| Arquivo | Responsabilidade |
|---|---|
| `Carro.java` | Guarda o estado do carro (ignição, marcha e velocidade) e aplica todas as regras |
| `novoCarro.java` | Classe principal: exibe o menu, lê o teclado e chama os métodos do carro |

Os atributos do carro são privados. O menu só consegue alterá-los por meio dos métodos, que verificam as regras antes de qualquer mudança.

## Como executar

É necessário o JDK 11 ou superior.

```bash
javac Carro.java novoCarro.java
java novoCarro
```

## Roteiro de teste

| Passo | Digitar | Resultado |
|---|---|---|
| 1 | `1` e depois `S` | O carro liga |
| 2 | `7` e depois `1` | Engata a primeira marcha |
| 3 | `3` e depois `25` | A velocidade sobe até 20 km/h e o carro pede a troca de marcha |
| 4 | `7` e depois `2` | Engata a segunda marcha |
| 5 | `5` e depois `esquerda` | O carro vira para a esquerda |
| 6 | `2` | O carro se recusa a desligar, por estar em movimento |
| 7 | `9` | O programa encerra |

## Conceitos praticados

- Classes, atributos privados e métodos
- Métodos de consulta com retorno (`int` e `boolean`)
- Estruturas de decisão: `if`, `else if`, `else` e `switch`
- Estruturas de repetição: `while` e `break`
- Operadores lógicos `&&` e `||`
- Leitura de dados com `Scanner`
