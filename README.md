# 🚗 Control Car Java

Sistema de simulação de controle de um veículo desenvolvido em Java,
com o objetivo de praticar Programação Orientada a Objetos (POO),
lógica de programação e tratamento de exceções.

## 📋 Funcionalidades

- Ligar e desligar o veículo.
- Acelerar e desacelerar.
- Trocar marchas sequencialmente.
- Verificar a velocidade e a marcha atual.
- Virar à direita e à esquerda.
- Validar os limites de velocidade.
- Tratar entradas inválidas do usuário.
- Interagir com o sistema através de um menu no console.

## ⚙️ Regras de negócio

- O veículo inicia desligado, em ponto morto e com velocidade zero.
- O veículo precisa estar ligado para realizar operações.
- A aceleração e desaceleração ocorrem de 1 em 1 km/h.
- A velocidade máxima é de 120 km/h.
- Não é permitido pular marchas.
- O veículo somente pode virar entre 1 e 40 km/h.
- O desligamento somente é permitido quando o veículo está parado
  e em ponto morto.

### Limites de velocidade por marcha

| Marcha | Velocidade |
|--------|------------|
| Ponto morto | 0 km/h |
| 1ª marcha | 0 a 20 km/h |
| 2ª marcha | 21 a 40 km/h |
| 3ª marcha | 41 a 60 km/h |
| 4ª marcha | 61 a 80 km/h |
| 5ª marcha | 81 a 100 km/h |
| 6ª marcha | 101 a 120 km/h |

A implementação permite uma exceção nos limites inferiores durante
a transição entre marchas, garantindo a continuidade da aceleração
e da desaceleração.

## 🛠️ Tecnologias utilizadas

- Java
- IntelliJ IDEA
- Git
- GitHub

## 📚 Conceitos aplicados

- Programação Orientada a Objetos (POO).
- Encapsulamento.
- Classes e objetos.
- Constantes e atributos.
- Métodos e parâmetros.
- Reutilização de código.
- Estruturas condicionais.
- Estruturas de repetição.
- Tratamento de exceções com try/catch.
- Separação de responsabilidades.
- Validação de regras de negócio.

## 📂 Estrutura do projeto

```text
control-car-java/
├── src/
│   ├── Carro.java
│   └── Main.java
├── .gitignore
└── README.md
```

## 🖥️ Menu do sistema

```text
======= CONTROLE DO VEÍCULO =======
1 - Ligar veículo
2 - Desligar veículo
3 - Acelerar
4 - Desacelerar
5 - Trocar marcha
6 - Verificar velocidade
7 - Virar à direita
8 - Virar à esquerda
0 - Sair
===================================
Escolha uma opção:
```

## 🚀 Como executar

### Pré-requisitos

- Java Development Kit (JDK).
- Git.

Clone o repositório:

```bash
git clone https://github.com/AdalbertoCarlos/control-car-java.git
```

Acesse a pasta do projeto:

```bash
cd control-car-java
```

Compile os arquivos:

```bash
javac -encoding UTF-8 -d out src/Carro.java src/Main.java
```

Execute o programa:

```bash
java -cp out Main
```

Também é possível executar diretamente pelo IntelliJ IDEA,
através da classe Main.java.

## 🎯 Objetivo do projeto

Consolidar os conhecimentos em Java e Programação Orientada a
Objetos, aplicando boas práticas de desenvolvimento, organização
de código e validação de regras de negócio.

## 👨‍💻 Autor

**Adalberto Carlos de Oliveira Junior**

[GitHub](https://github.com/AdalbertoCarlos)
