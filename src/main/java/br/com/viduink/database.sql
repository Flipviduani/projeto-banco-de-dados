create table clientes(
id      uuid primary key,
nome    varchar(100),
cpf     varchar(14));

create table enderecos(
    id          uuid primary key,
    logradouro  varchar(100),
    numero      varchar(15),
    complemento varchar(50),
    bairro      varchar(50),
    cidade      varchar(50),
    uf          varchar(2),
    cep         varchar(9),
    cliente_id uuid,
    foreign key(cliente_id)
        references clientes(id));
