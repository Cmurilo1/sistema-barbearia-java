#!/bin/sh
set -eu

# O Compose escolhe uma porta livre e cria um volume exclusivo por execução.
export BARBEARIA_DB_HOST=127.0.0.1 BARBEARIA_DB_PORTA=0
export BARBEARIA_DB_USUARIO=teste BARBEARIA_DB_SENHA=teste_local MYSQL_ROOT_PASSWORD=teste_root
projeto="barbearia_teste_$(date +%s)_$$"
compose() {
    docker compose -f docker-compose.yml -p "$projeto" "$@"
}
trap 'compose down -v' EXIT
compose up -d --wait mysql
endereco=$(compose port mysql 3306)
export BARBEARIA_DB_PORTA="${endereco##*:}" BARBEARIA_TESTE_ISOLADO=true
"${MVN:-./mvnw}" test -Dtest=BarbeariaIT
