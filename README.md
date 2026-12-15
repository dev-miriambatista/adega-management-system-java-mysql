# Adega Management System


Aplicação de console para gerenciamento de estoque de bebidas, desenvolvida em Java e conectada ao MySQL. O projeto aplica arquitetura em camadas e separa a interface, as regras de negócio e o acesso a dados.


## Funcionalidades


- Cadastro, edição, remoção e listagem de bebidas.
- Controle de quantidades em estoque e atualização após consumo.
- Busca e filtros por nome, tipo e categoria.
- Cálculo do valor total do estoque e identificação do item de maior valor.
- Exibição de informações sobre origem, degustação e harmonização.


## Arquitetura e tecnologias


A aplicação utiliza Java 17+, MySQL 8.0, JDBC e Git. O código é organizado em camadas Model, View, Controller, Service e Repository/DAO, com Factory para criação de objetos.


## Requisitos


- JDK 17 ou superior.
- MySQL 8.0.
- MySQL Connector/J disponível em `lib/mysql-connector-j.jar`, caminho esperado pelos scripts `build.sh` e `run.sh`.


## Como executar


1. Clone o repositório e entre na pasta do projeto.
2. Configure o MySQL Connector/J no caminho `lib/mysql-connector-j.jar`.
3. Crie o banco e carregue a estrutura e os dados iniciais executando o script existente:


   ```bash
   mysql -u root -p < setup_banco.sql
   ```


4. Configure as variáveis de ambiente para a conexão. A URL padrão é `jdbc:mysql://localhost:3306/adega` e o usuário padrão é `root`; a senha deve ser informada em `ADEGA_DB_PASSWORD`.


   ```bash
   export ADEGA_DB_URL='jdbc:mysql://localhost:3306/adega?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC'
   export ADEGA_DB_USER='root'
   export ADEGA_DB_PASSWORD='sua_senha'
   ```


5. Inicie a aplicação. O script compila o projeto se necessário:


   ```bash
   bash run.sh
   ```


Também é possível compilar separadamente com `bash build.sh` e executar com `bash run.sh`.


## Imagem do projeto


![Tela do sistema de adega](docs/projetoAdega.png)


## Próximos passos


- Migrar para Spring Boot e disponibilizar uma API REST.
- Criar uma interface web responsiva.
- Implementar autenticação e um painel analítico.


Desenvolvido por Miriam Batista como parte dos estudos em Engenharia de Software.

