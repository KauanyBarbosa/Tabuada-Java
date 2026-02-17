<h1>
  📘Projeto Tabuada em Java
</h1>
O **Projeto Tabuada em Java** é uma aplicação desenvolvida para execução no terminal, permitindo ao usuário visualizar tabuadas de forma interativa.

O programa apresenta um menu onde é possível escolher:

- Tabuada do **1 ao 10**
- Exibir **todas as tabuadas**
- Encerrar o sistema quando desejar

Este projeto foi criado com foco no aprendizado dos conceitos fundamentais da linguagem Java e da lógica de programação.

<p>
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white">
  <img src="https://img.shields.io/badge/Status-Concluído-success?style=for-the-badge">
  <img src="https://img.shields.io/badge/Nível-Iniciante-blue?style=for-the-badge">
  <img src="https://img.shields.io/github/stars/seu-usuario/seu-repositorio?style=for-the-badge">
</p>

## 🖥️ Demonstração

```text
============== TABUADA ==============
- 1       - 4     - 7     - 10
- 2       - 5     - 8     - 11 (Todos)
- 3       - 6     - 9     - 0 (Sair)
=====================================
Escolha uma Opção:

```
## 🚀 Funcionalidades

✅ Menu interativo

✅ Tabuada individual (1–10)

✅ Todas as tabuadas automaticamente

✅ Validação de opções inválidas

✅ Loop contínuo até sair

## 🧠 Conceitos Praticados

 - while → repetição do programa

 - for → cálculo das tabuadas

 - switch case → controle do menu

 - Scanner → entrada de dados

 - Organização de fluxo lógico

## 💻 Tecnologias

☕ Java

💻 Terminal

🧩 VS Code / IntelliJ / Eclipse

## 📂 Estrutura
```
📦 tabuada-java
 ┣ 📜 App.java
 ┗ 📜 README.md
```
## ▶️ Como Executar

```bash
🔹 Clonar o repositório
git clone https://github.com/KauanyBarbosa/Tabuada-Java.git

🔹 Entrar na pasta
cd tabuada-java

🔹 Compilar
javac App.java

🔹 Executar
java App

```

## 🌸 Fluxograma do Programa

```mermaid
flowchart TD
    A([🚀 Início do Programa])
    B[Exibir Menu]
    C{Escolher Opção}

    D[Mostrar Tabuada]
    E[Mostrar Todas]
    F[Opção Inválida]
    G([Encerrar])

    A --> B
    B --> C

    C -->|1 a 10| D --> B
    C -->|11| E --> B
    C -->|0| G
    C -->|Outro valor| F --> B
```
---
<p align="center"> <b>Kauany Barbosa</b><br> Estudante de Desenvolvimento de Sistemas 💻✨ </p>