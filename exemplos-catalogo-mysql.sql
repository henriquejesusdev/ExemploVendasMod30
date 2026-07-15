create table if not exists tb_produto_catalogo (
    id bigint auto_increment primary key,
    codigo varchar(10) not null,
    nome varchar(50) not null,
    descricao varchar(100) not null,
    valor decimal(10,2) not null,
    categoria varchar(50) not null,
    constraint uk_codigo_produto_catalogo unique (codigo)
);
