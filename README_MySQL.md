# 🍷 Adega do Lindo — MySQL

## Pré-requisitos

- Java 11 ou superior
- MySQL 8.x rodando em `localhost:3306`
- Banco de dados criado (veja abaixo)

---

## 1. Criar o banco

Execute o script SQL incluso:

```bash
mysql -u root -p < Adega_MySQL.sql
```

Ou cole o conteúdo de `Adega_MySQL.sql` diretamente no MySQL Workbench / DBeaver.

---

## 2. Compilar

```bash
./build.sh
```

No Windows (PowerShell):

```powershell
javac -encoding UTF-8 -cp "lib/mysql-connector-j.jar" -d out $(Get-ChildItem src -Recurse -Filter *.java | Where-Object { $_.Name -ne "module-info.java" } | ForEach-Object { $_.FullName })
```

---

## 3. Executar

```bash
./run.sh
```

### Com senha no MySQL:

```bash
ADEGA_DB_PASSWORD="minhasenha" ./run.sh
```

### Com configuração completa via variáveis de ambiente:

```bash
export ADEGA_DB_URL="jdbc:mysql://localhost:3306/adega?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
export ADEGA_DB_USER="root"
export ADEGA_DB_PASSWORD="minhasenha"
./run.sh
```

### Windows (CMD):

```cmd
set ADEGA_DB_PASSWORD=minhasenha
java -cp "out;lib/mysql-connector-j.jar" MAIN.Adega
```

---

## Modo sem banco (teste)

Se o MySQL não estiver disponível, a aplicação inicia automaticamente
com dados de exemplo (sem persistência). Ideal para testes rápidos.

---

## Estrutura do projeto

```
src/
  MAIN/       Adega.java          — ponto de entrada
  MODEL/      Bebida, Vinho, ...  — entidades
  DAO/        BebidaDAO.java      — acesso ao banco
  SERVICE/    Cadastrar, Editar,  — regras de negócio
  UTIL/       Conexao, Layout ... — utilitários
  VIEW/       Historia, Receitas  — exibição
lib/
  mysql-connector-j.jar           — driver MySQL
Adega_MySQL.sql                   — script de criação do banco
```
