# Projeto Adega - Arquitetura MVC + Camadas

Este projeto foi refatorado para seguir a arquitetura **MVC (Model-View-Controller)** combinada com **Arquitetura em Camadas**, conforme sugerido.

## Estrutura de Pastas

- **`src/MODEL`**: Contém as entidades do sistema (`Bebida`, `Vinho`, `Espumante`, `Uisque`).
- **`src/VIEW`**: Contém a lógica de interface com o usuário (`AdegaView`, `Historia`, `Jantar`, `Receitas`).
- **`src/CONTROLLER`**: Contém o `AdegaController`, que orquestra a comunicação entre a View e o Service.
- **`src/SERVICE`**: Contém a lógica de negócio (`BebidaService`, `BebidaFactory`, `Cadastrar`, `Editar`, etc.).
- **`src/REPOSITORY`**: Contém a camada de persistência de dados (`BebidaRepository` interface e `BebidaDAO` implementação).
- **`src/UTIL`**: Classes utilitárias (`Conexao`, `Layout`, `ValidationUtil`, `Cores`).
- **`src/MAIN`**: Ponto de entrada da aplicação (`Adega.java`).

## Benefícios da Refatoração

1.  **Separação de Responsabilidades**: A lógica de interface (View) não se mistura mais com a lógica de acesso a dados (Repository) ou regras de negócio (Service).
2.  **Facilidade de Manutenção**: Alterações no banco de dados afetam apenas o `BebidaDAO`. Alterações na interface afetam apenas a `AdegaView`.
3.  **Testabilidade**: A lógica de negócio no `BebidaService` pode ser testada independentemente da interface.
4.  **Flexibilidade**: O uso da interface `BebidaRepository` permite trocar facilmente o mecanismo de armazenamento (ex: de MySQL para um arquivo JSON ou memória) sem alterar o restante do sistema.

## Como Executar

1.  Certifique-se de ter o JDK 11 instalado.
2.  Execute o script `./build.sh` para compilar.
3.  Execute o script `./run.sh` para iniciar o sistema.
