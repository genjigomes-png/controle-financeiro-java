# 💰 Sistema de Controle Financeiro Pessoal (Java)

Aplicação de linha de comando (CLI) desenvolvida em **Java puro** para gerenciamento de receitas e despesas pessoais, com cálculo automático de saldo e persistência de dados em formato CSV (compatível com Microsoft Excel e Google Planilhas).

Projeto criado com foco na aplicação prática de **Programação Orientada a Objetos (POO)**, manipulação de arquivos e boas práticas de tratamento de exceções.

---

## 🚀 Funcionalidades

- **Cadastro de Receitas e Despesas:** Registro de movimentações com descrição, categoria, valor e data automática.
- **Extrato e Cálculo de Saldo:** Exibição formatada do histórico completo e cálculo dinâmico do saldo atual.
- **Persistência Automática (`extrato.csv`):** Salva todas as transações em disco a cada novo registro e carrega o histórico automaticamente ao iniciar o sistema.
- **Validação de Entradas:** Tratamento de erros para impedir falhas por digitação incorreta (valores negativos ou textos no lugar de números).

---

## 🛠️ Tecnologias e Conceitos Aplicados

- **Linguagem:** Java (JDK 17+)
- **Programação Orientada a Objetos:** Encapsulamento, construtores sobrecarregados e separação de responsabilidades entre camadas (`Transacao`, `GerenciadorFinanceiro` e `Main`).
- **Java Collections (`ArrayList`):** Gerenciamento dinâmico das transações em memória.
- **Manipulação de Arquivos (`java.nio.file` e `java.io`):** Leitura e escrita eficiente com `BufferedReader` e `BufferedWriter`.
- **API de Datas (`java.time.LocalDate`):** Registro e formatação padronizada de datas.
- **Tratamento de Exceções (`try-catch`):** Garantia de estabilidade na leitura de dados do usuário e acesso a arquivos.

---

## 📂 Estrutura do Projeto

```text
ControleDespesas/
├── src/
│   └── financeiro/               # (Opcional, caso utilize pacotes)
│       ├── Main.java             # Interface de menu no terminal e leitura de entradas
│       ├── GerenciadorFinanceiro.java # Regras de negócio, cálculo de saldo e I/O CSV
│       └── Transacao.java        # Classe modelo representando cada movimentação
├── extrato.csv                   # Arquivo gerado automaticamente após o primeiro registro
└── README.md
```

---

## ⚙️ Como Executar o Projeto

### Pré-requisitos
- Ter o **Java JDK** (versão 11 ou superior) instalado na máquina.

### Passo a passo via Terminal
1. Clone este repositório:
   ```bash
   git clone https://github.com
   ```
2. Acesse a pasta do código-fonte:
   ```bash
   cd controle-financeiro-java/src
   ```
3. Compile os arquivos Java:
   ```bash
   javac *.java
   ```
   *(Se estiver usando o pacote `financeiro`, execute `javac financeiro/*.java`)*

4. Execute a aplicação:
   ```bash
   java Main
   ```
   *(Ou `java financeiro.Main`, caso utilize o pacote)*

---

## 💻 Exemplo de Uso

```text
=== CONTROLE FINANCEIRO ===
1. Adicionar Receita
2. Adicionar Despesa
3. Ver Extrato e Saldo
4. Sair
Escolha uma opção: 1
Descrição (ex: Salário, Mercado): Salário Mensal
Categoria (ex: Trabalho, Alimentação): Trabalho
Valor (ex: 150.50): 2500.00
RECEITA registrada e salva em 'extrato.csv'!

--- EXTRATO ---
[2026-11-26] Trabalho     | Salário Mensal  | + R\$ 2500,00
SALDO ATUAL: R\$ 2500,00
```

---

## 🔮 Próximas Melhorias (Roadmap)

- [ ] Filtro de transações por categoria e por mês.
- [ ] Opção para editar ou remover uma movimentação específica.
- [ ] Migração futura da persistência para banco de dados relacional (PostgreSQL/MySQL).

---

## 👤 Autor

Desenvolvido por **[Gabriel Antonio Guerra Gomes]**  
[![GitHub](https://github.com/genjigomes-png/controle-financeiro-java.git)
