# 🏗️ Arquitetura Detalhada: Adega Management System

Este documento fornece uma visão técnica profunda sobre a engenharia por trás do **Adega Management System**. O projeto foi concebido não apenas como uma ferramenta de gestão, mas como um exemplo prático de aplicação de boas práticas de desenvolvimento de software, padrões de projeto e arquitetura em camadas.

---

## 📐 1. O Padrão MVC (Model-View-Controller)

A escolha do padrão **MVC** foi fundamental para garantir a **separação de responsabilidades**. Isso permite que a lógica de negócio, a interface com o usuário e o acesso aos dados evoluam de forma independente.

### 🔹 Model (Camada de Dados e Negócio)
A camada Model não contém apenas dados, mas a inteligência do domínio.
- **Entidades**: Classes como `Vinho`, `Uisque` e `Espumante` herdam de uma classe base `Bebida`.
- **Polimorfismo**: Cada tipo de bebida implementa seus próprios métodos de exibição e regras específicas (como a `idade` para uísques ou `tipo` para vinhos), permitindo que o sistema trate todas como `Bebida` de forma genérica.

### 🔹 View (Camada de Interface)
Responsável exclusivamente por apresentar os dados ao usuário e capturar entradas.
- **Abstração de Layout**: Utilizamos a classe `Layout` para padronizar cores ANSI, cabeçalhos e divisores, garantindo uma identidade visual consistente em todo o console.
- **Isolamento**: A View nunca acessa o banco de dados diretamente; ela apenas "pede" informações ao Controller.

### 🔹 Controller (Camada de Orquestração)
O `AdegaController` atua como o mediador.
- **Fluxo de Controle**: Ele interpreta as ações do usuário na View e decide qual Service deve ser acionado.
- **Gerenciamento de Estado**: Mantém a sincronia entre o que o usuário vê e o que o sistema processa.

---

## 🔄 2. Fluxo de Execução e Ciclo de Vida dos Dados

Para entender a robustez do sistema, observe o caminho percorrido por uma informação, como a exibição de uma **História**:

1.  **Entrada**: O usuário seleciona a opção na `AdegaView`.
2.  **Requisição**: O `AdegaController` recebe o termo de busca e aciona o `BebidaService`.
3.  **Persistência**: O `BebidaService` chama o `BebidaDAO`. Aqui ocorre a mágica do **JDBC**: o DAO executa uma query SQL no **MySQL**, recupera os dados brutos e os transforma (mapeia) em objetos Java reais.
4.  **Processamento**: O Service aplica regras (como verificar se a história está vazia e aplicar um fallback para uma história padrão).
5.  **Saída**: A `View` recebe o objeto processado e utiliza o `Layout` para imprimir na tela com a formatação adequada.

---

## 🛠️ 3. Padrões de Projeto e Princípios SOLID

O sistema aplica padrões reconhecidos pela indústria para resolver problemas comuns de software:

### 🏆 Factory Method (`BebidaFactory`)
**Problema**: Como criar objetos complexos (`Vinho`, `Uisque`, etc.) sem espalhar `if/else` por todo o código de cadastro?
**Solução**: A Factory centraliza a criação. O sistema apenas diz "quero um Uísque" e a Factory se encarrega de instanciar a classe correta com os parâmetros certos. Isso respeita o **Princípio do Aberto/Fechado (OCP)**.

### 🏆 Data Access Object (`BebidaDAO`)
**Problema**: O código Java não deve ficar "sujo" com comandos SQL.
**Solução**: O DAO isola toda a lógica de banco de dados. Se amanhã decidirmos usar arquivos JSON ou outro banco de dados, alteramos apenas o DAO, e o restante do sistema (Service, Controller, View) nem perceberá a mudança.

### 🏆 Tratamento de Exceções Customizadas (`AdegaException`)
Em vez de usar erros genéricos do Java, criamos a `AdegaException`. Isso permite que o sistema capture falhas específicas da nossa regra de negócio e apresente mensagens amigáveis ao usuário, em vez de "stack traces" técnicos confusos.

---

## 🚀 4. Considerações de Escalabilidade

O sistema foi desenhado para ser o ponto de partida de algo maior:
- **Pronto para Web**: Como a lógica de negócio está isolada no `Service`, poderíamos facilmente substituir a `View` de console por uma **API Spring Boot** sem tocar em uma única linha de código de cálculo ou banco de dados.
- **Resiliência**: O sistema possui um modo de "Dados de Teste" (`DadosTeste.java`), garantindo que a aplicação funcione mesmo se o banco de dados estiver temporariamente indisponível.

---
> "Arquitetura de software não é sobre o que você constrói, mas sobre como você organiza o que constrói para que possa continuar crescendo."
