# Exemplo Vendas Mod30

Este projeto implementa um cadastro simples de clientes, produtos e vendas com operações CRUD usando Java, JDBC e PostgreSQL.

## Novidades

Foram adicionados novos atributos para integrar o fluxo completo de cadastro, leitura, atualização e exclusão:

- Cliente: campo email
- Produto: campo categoria

## Pré-requisitos

- Java 17+
- Maven 3.8+
- PostgreSQL rodando localmente

## Banco de dados

O projeto pode usar tanto um PostgreSQL local quanto um PostgreSQL remoto hospedado em nuvem. Para usar um serviço online, como Neon, Supabase, Railway ou Render, defina as variáveis de ambiente abaixo antes de rodar o projeto:

- DB_URL: URL JDBC completa do banco
- DB_HOST: host do banco (caso não use DB_URL)
- DB_PORT: porta do banco (padrão 15432)
- DB_NAME: nome do banco
- DB_USER: usuário
- DB_PASSWORD: senha

Você pode criar o banco e as tabelas usando o script em [exemplos.sql](exemplos.sql).

Exemplo com um banco remoto:

```bash
$env:DB_URL="jdbc:postgresql://<host>:5432/<database>?sslmode=require"
$env:DB_USER="<usuario>"
$env:DB_PASSWORD="<senha>"
```

## Como executar

### Opção 1: usar PostgreSQL com Docker Compose

1. Na raiz do projeto, execute:

```bash
docker compose up -d
```

2. O banco ficará disponível em:

- host: localhost
- porta: 15432
- banco: vendas_online_2
- usuário: postgres
- senha: admin

3. Execute o script SQL:

### Opção 2: usar um banco PostgreSQL remoto

1. Configure as variáveis de ambiente do banco (local ou remoto).
2. Execute o script SQL:

```bash
psql -h localhost -p 15432 -U postgres -d vendas_online_2 -f exemplos.sql
```

3. Compile e rode os testes:

```bash
mvn test
```

4. Para rodar apenas uma suíte específica:

```bash
mvn -Dtest=ClienteDAOTest test
```

## Estrutura do projeto

- src/main/java: classes de domínio, DAO, serviços e conexões
- src/test/java: testes de DAO e serviços

## Observação

Os testes de integração dependem de um banco PostgreSQL disponível na porta 15432. Se o banco não estiver acessível, os testes irão falhar com erro de conexão.
