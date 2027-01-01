MVN ?= ./mvnw
COMPOSE ?= docker compose

.PHONY: integration help up down migrate run start test build clean

help:
	@echo "make start   Sobe o MySQL, aplica migrations e abre o terminal"
	@echo "make up      Inicia o MySQL e aguarda a conexão"
	@echo "make down    Encerra o MySQL preservando o volume"
	@echo "make migrate Aplica migrations pendentes"
	@echo "make run     Migra e abre o terminal com o banco em execução"
	@echo "make test    Executa testes unitários"
	@echo "make integration   Testa o CRUD em MySQL descartável"
	@echo "make build   Compila, testa e empacota"
	@echo "make clean   Limpa a compilação"

up:
	$(COMPOSE) up -d --wait mysql

down:
	$(COMPOSE) down

migrate:
	$(MVN) -q compile exec:java -Dexec.args=migrate

run:
	$(MVN) -q compile exec:java

start: up
	$(MAKE) run

test:
	$(MVN) test

build:
	$(MVN) package

clean:
	$(MVN) clean

integration:
	MVN="$(MVN)" sh src/test/integration.sh
