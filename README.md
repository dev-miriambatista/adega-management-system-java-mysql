# 🍷 Adega Management System

Sistema completo de gerenciamento de adega desenvolvido em **Java**, utilizando o padrão de arquitetura **MVC (Model-View-Controller)** e persistência de dados com **MySQL**. O projeto foi desenhado para simular um ambiente real de controle de estoque, oferecendo funcionalidades avançadas de busca, filtragem e gestão de bebidas finas (Vinhos, Espumantes e Uísques).

## 🚀 Funcionalidades Principais

- **Gestão de Estoque**: Cadastro, edição, remoção e listagem de bebidas com controle de quantidade em tempo real.
- **Inteligência de Dados**: Cálculo automático do valor total do estoque e identificação da bebida de maior valor.
- **Experiência do Usuário**: Sistema de "Conta História" que fornece descrições detalhadas (aproximadamente 500 caracteres) sobre a origem, notas de degustação e harmonização de cada rótulo.
- **Simulação de Consumo**: Funcionalidade para "servir" bebidas, atualizando automaticamente o estoque no banco de dados.
- **Busca Avançada**: Filtros por nome, tipo e categoria para localização rápida de itens.

## 🧠 Arquitetura e Padrões de Projeto

O projeto segue princípios de **Clean Code** e separação de responsabilidades:

- **Model**: Entidades de negócio (Bebida, Vinho, Espumante, Uísque) com herança e polimorfismo.
- **View**: Interface de console rica, utilizando cores ANSI e layouts estruturados para melhor legibilidade.
- **Controller**: Orquestração do fluxo da aplicação e interação entre o usuário e os serviços.
- **Service**: Camada de lógica de negócio isolada, garantindo que as regras de estoque e cálculos sejam independentes da interface.
- **Repository (DAO)**: Implementação do padrão Data Access Object para comunicação robusta com o MySQL via JDBC.
- **Factory**: Uso do padrão Factory para criação padronizada de objetos complexos.

## 🛠️ Tecnologias Utilizadas

- **Linguagem**: Java 17+
- **Banco de Dados**: MySQL 8.0
- **Conectividade**: JDBC (Java Database Connectivity)
- **Ferramentas**: Git para versionamento

## ⚙️ Como Executar

1. **Banco de Dados**: Execute o script `adega_completa_v3.sql` no seu MySQL para criar a estrutura e carregar os dados iniciais.
2. **Configuração**: Certifique-se de configurar as variáveis de ambiente para conexão:
   - `ADEGA_DB_URL`
   - `ADEGA_DB_USER`
   - `ADEGA_DB_PASSWORD`
3. **Execução**: Compile e execute a classe `MAIN.Adega`.

## 📌 Próximos Passos (Roadmap)

- [ ] Migração para **Spring Boot** para criação de uma API REST.
- [ ] Desenvolvimento de uma interface web responsiva com **React**.
- [ ] Implementação de autenticação de usuários e níveis de acesso.
- [ ] Dashboard analítico com gráficos de consumo e tendências.

---
Desenvolvido por Miriam Batista como parte da minha evolução contínua em Engenharia de Software.
