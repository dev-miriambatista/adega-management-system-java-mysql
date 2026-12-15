# 🍷 Adega Management System



Sistema completo de gerenciamento de adega desenvolvido em **Java**, utilizando o padrão de arquitetura **MVC (Model-View-Controller)** e persistência de dados com **MySQL**. O projeto foi desenhado para simular um ambiente real de controle de estoque, oferecendo funcionalidades avançadas de busca, filtragem e gestão de bebidas finas (Vinhos, Espumantes e Uísques).



## 🚀 Funcionalidades Principais



- **Gestão de Estoque**: Cadastro, edição, remoção e listagem de bebidas com controle de quantidade em tempo real.
- 
- **Inteligência de Dados**: Cálculo automático do valor total do estoque e identificação da bebida de maior valor.
- 
- **Experiência do Usuário**: Sistema de "Conta História" com descrições sobre origem, degustação e harmonização.
- 
- **Simulação de Consumo**: Funcionalidade para servir bebidas e atualizar o estoque.
- 
- **Busca Avançada**: Filtros por nome, tipo e categoria.
- 


## 🧠 Arquitetura e Padrões de Projeto



O projeto segue princípios de **Clean Code** e separação de responsabilidades. O Model representa as entidades de negócio, a View oferece a interface de console, o Controller coordena o fluxo, o Service concentra as regras, o Repository/DAO acessa o MySQL via JDBC e a Factory padroniza a criação de objetos.



## 🛠️ Tecnologias Utilizadas



Java 17+, MySQL 8.0, JDBC e Git.



## ⚙️ Como Executar



1. Execute o script `adega_completa_v3.sql` no MySQL para criar a estrutura e carregar os dados iniciais.
2. 
2. Configure `ADEGA_DB_URL`, `ADEGA_DB_USER` e `ADEGA_DB_PASSWORD` no ambiente local.
3. 
3. Compile e execute a classe `MAIN.Adega`.
4. 


## Imagem do projeto



![Tela do sistema de adega](docs/projetoAdega.png)



A imagem acima apresenta a interface do projeto. O script SQL utilizado na configuração é `adega_completa_v3.sql`.



## 📌 Próximos Passos



- Migração para Spring Boot e API REST.
- 
- Interface web responsiva.
- 
- Autenticação e dashboard analítico.
- 


Desenvolvido por Miriam Batista como parte da evolução em Engenharia de Software.










