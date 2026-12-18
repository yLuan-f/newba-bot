create table player(
    id bigserial primary key,
    discord_id  varchar(20) not null unique,
    steam_id64 varchar(20) not null unique
);