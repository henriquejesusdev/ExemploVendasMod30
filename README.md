# Exemplo Vendas Mod30

Projeto Java 17 com cadastro de clientes, produtos e vendas usando JPA/Hibernate no banco principal.

## Arquitetura com multiplos bancos

O fluxo principal continua no PostgreSQL principal para preservar os relacionamentos JPA entre `Cliente`, `Produto`, `Venda` e `ProdutoQuantidade`.

A demonstracao de mais de um banco foi adicionada com responsabilidades separadas:

| Banco | Porta | Responsabilidade |
|---|---:|---|
| PostgreSQL principal | 15432 | Dados transacionais do sistema de vendas |
| PostgreSQL auditoria | 25432 | Auditoria relacional das operacoes |
| MySQL catalogo | 3306 | Catalogo externo/sincronizado de produtos |
| MongoDB eventos | 27017 | Eventos flexiveis em documentos |

Essa divisao evita relacionamentos JPA entre bancos diferentes e ainda demonstra o uso pratico de multiplas fontes de dados.

## Resumo da implementacao

A branch usada para esta atividade e `feature-multiplos-bancos`.

Foram adicionados:

- drivers do MySQL e MongoDB no `pom.xml`;
- novos servicos no `docker-compose.yml` para PostgreSQL auditoria, MySQL catalogo e MongoDB eventos;
- scripts SQL separados para criar as tabelas dos bancos externos;
- factories de conexao para cada banco externo;
- DAOs especificos para auditoria, catalogo e eventos;
- `MultiBancoService` para centralizar a demonstracao do uso dos bancos externos;
- teste unitario `MultiBancoServiceTest`, sem dependencia dos bancos reais.

O PostgreSQL principal continua sendo o banco transacional do projeto para evitar quebrar os relacionamentos JPA existentes. Os outros bancos entram como integracoes externas:

- PostgreSQL auditoria recebe registros de auditoria;
- MySQL catalogo recebe produtos sincronizados;
- MongoDB eventos recebe eventos em formato de documento.

## Pre-requisitos

- Java 17+
- Maven 3.8+
- Docker e Docker Compose

## Subir bancos locais

Na raiz do projeto:

```bash
docker compose up -d
```

Inicialize os bancos relacionais:

```bash
psql -h localhost -p 15432 -U postgres -d vendas_online_2 -f exemplos.sql
psql -h localhost -p 25432 -U postgres -d vendas_auditoria -f exemplos-auditoria-postgres.sql
mysql -h localhost -P 3306 -u mysql -padmin vendas_catalogo < exemplos-catalogo-mysql.sql
```

O MongoDB cria o banco `vendas_eventos` quando o primeiro documento for gravado.

## Variaveis de ambiente

### PostgreSQL principal

- `DB_URL`
- `DB_HOST` padrao `localhost`
- `DB_PORT` padrao `15432`
- `DB_NAME` padrao `vendas_online_2`
- `DB_USER` padrao `postgres`
- `DB_PASSWORD` padrao `admin`

### PostgreSQL auditoria

- `AUDIT_DB_URL`
- `AUDIT_DB_HOST` padrao `localhost`
- `AUDIT_DB_PORT` padrao `25432`
- `AUDIT_DB_NAME` padrao `vendas_auditoria`
- `AUDIT_DB_USER` padrao `postgres`
- `AUDIT_DB_PASSWORD` padrao `admin`

### MySQL catalogo

- `MYSQL_DB_URL`
- `MYSQL_DB_HOST` padrao `localhost`
- `MYSQL_DB_PORT` padrao `3306`
- `MYSQL_DB_NAME` padrao `vendas_catalogo`
- `MYSQL_DB_USER` padrao `mysql`
- `MYSQL_DB_PASSWORD` padrao `admin`

### MongoDB eventos

- `MONGO_DB_URI`
- `MONGO_DB_HOST` padrao `localhost`
- `MONGO_DB_PORT` padrao `27017`
- `MONGO_DB_NAME` padrao `vendas_eventos`
- `MONGO_DB_USER` padrao `mongo`
- `MONGO_DB_PASSWORD` padrao `admin`

## Classes adicionadas

- `br.com.rpires.dao.multibanco.AuditoriaPostgresConnectionFactory`
- `br.com.rpires.dao.multibanco.MySqlConnectionFactory`
- `br.com.rpires.dao.multibanco.MongoConnectionFactory`
- `br.com.rpires.dao.multibanco.AuditoriaPostgresDAO`
- `br.com.rpires.dao.multibanco.CatalogoMySqlDAO`
- `br.com.rpires.dao.multibanco.EventosMongoDAO`
- `br.com.rpires.services.MultiBancoService`

O `MultiBancoService` centraliza a demonstracao de escrita nos bancos externos sem alterar o CRUD principal.

## Executar testes

```bash
mvn test
```

Os testes de integracao dependem do PostgreSQL principal rodando na porta `15432`.

Para validar apenas a parte nova de multiplos bancos sem depender dos bancos reais:

```bash
mvn -Dtest=MultiBancoServiceTest test
```

Comandos usados para validar a compilacao durante a implementacao:

```bash
mvn -q -DskipTests test
mvn -q -Dtest=MultiBancoServiceTest test
```
