create table if not exists tb_auditoria (
    id bigserial primary key,
    origem varchar(100) not null,
    acao varchar(100) not null,
    detalhe varchar(255) not null,
    data_evento timestamptz not null
);
