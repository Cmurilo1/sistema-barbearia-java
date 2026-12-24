-- Projeto Barbearia - Etapa 3
-- Arquitetura atual do banco de dados (MySQL)
-- Sem senha e sem dados de clientes: só a estrutura da tabela.

CREATE DATABASE IF NOT EXISTS barbearia;
USE barbearia;

CREATE TABLE IF NOT EXISTS agendamentos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cliente VARCHAR(100),
    servico VARCHAR(50),
    horario INT,
    CONSTRAINT uk_agendamentos_horario UNIQUE (horario)
);

-- Regras que já estão no banco:
-- 1. id é gerado automaticamente pelo MySQL.
-- 2. horario é UNIQUE: dois clientes não ocupam o mesmo horário.
-- 3. O Java grava com PreparedStatement e parâmetros (?),
--    sem montar o SQL com texto digitado pelo usuário.
--
-- Próxima evolução prevista, quando houver mais de um barbeiro:
-- criar a tabela barbeiros e ligar agendamentos a ela por chave
-- estrangeira. A regra de horário ocupado passa a ser
-- barbeiro + horario, e não só horario.