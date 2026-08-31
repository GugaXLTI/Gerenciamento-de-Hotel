# 🏨 Sistema de Gerenciamento de Hotel

Sistema desenvolvido em Java para gerenciar clientes, funcionários, quartos e reservas de um hotel.  
Projeto criado para praticar Programação Orientada a Objetos com **herança**, manipulação de **datas (`LocalDate`)** e cálculos de diárias.

---

## 📋 Funcionalidades

- ✅ **Autenticação de usuário** (criar conta, login, logout)
- ✅ **Cadastro e listagem** de:
  - Clientes (nome, CPF, telefone, e-mail, endereço)
  - Funcionários (nome, cargo, salário)
  - Quartos (número, tipo, preço diária, disponibilidade)
- ✅ **Edição de quartos** (preço e disponibilidade)
- ✅ **Criação de reservas** com:
  - Validação de disponibilidade do quarto
  - Cálculo automático de diárias (`ChronoUnit.DAYS.between`)
  - Cálculo do valor total
- ✅ **Finalização de reserva** (checkout – libera o quarto)
- ✅ **Cancelamento de reserva** (libera o quarto e zera o valor)
- ✅ **Relatórios**:
  - Ocupação do hotel (%)
  - Faturamento total
  - Cliente com mais reservas

---

## 🛠️ Tecnologias utilizadas

- **Java** (JDK 11 ou superior)
- **ArrayList** – armazenamento dinâmico de dados
- **LocalDate / DateTimeFormatter / ChronoUnit** – manipulação de datas e cálculo de diárias
- **Herança** – `Cliente` e `Funcionario` herdam de `Pessoa`
- **Scanner** – interação com o usuário via console
- **POO** – encapsulamento, métodos e organização

---

## 🚀 Como executar

### Pré-requisitos
- Ter o Java JDK instalado (versão 11 ou superior)
- Um terminal ou IDE (Eclipse, IntelliJ, VS Code)

---

### Passo a passo
1. Clone o repositório:
   ```bash
   git clone https://github.com/GugaXLTI/Gerenciamento-de-Hotel.git

2. Acesse a pasta do projeto:
   cd Gerenciamento-de-Hotel

3. Compile os arquivos:
   javac src/*.java

4. Execute o programa:
  java src/Main

---

## 📂 Estrutura do projeto
Gerenciamento-de-Hotel/
│
├── src/
│   ├── Main.java
│   ├── Pessoa.java
│   ├── Cliente.java
│   ├── Funcionario.java
│   ├── Quarto.java
│   └── Reserva.java
│
├── README.md
└── .gitignore

---

## 🧠 O que há de novo neste projeto
. Herança: Cliente e Funcionario herdam de Pessoa (reutilização de atributos como nome, telefone, e-mail).
. Datas com LocalDate: check-in e check-out são armazenados como LocalDate, com validação e cálculo automático de diárias.
. Cálculo de total: diárias × preço do quarto.
. Relatórios personalizados: ocupação, faturamento e cliente com mais reservas.

---

## 👤 Autor
Gustavo Piteira – GitHub

---

## 📌 Status do projeto
✅ Finalizado – versão 1.0 (em memória, sem persistência em arquivo)

---

## 🔮 Próximos passos (sugestões)
. Persistência de dados em arquivos .txt ou .csv
. Encapsulamento completo (private + getters/setters)
. Tratamento de exceções (try-catch)
. Conexão com banco de dados (JDBC)
