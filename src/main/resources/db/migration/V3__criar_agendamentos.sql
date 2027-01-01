CREATE TABLE agendamentos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cliente_id BIGINT NOT NULL,
    servico_id BIGINT NOT NULL,
    horario TINYINT NOT NULL,
    CONSTRAINT fk_agendamento_cliente FOREIGN KEY (cliente_id) REFERENCES clientes(id),
    CONSTRAINT fk_agendamento_servico FOREIGN KEY (servico_id) REFERENCES servicos(id),
    CONSTRAINT uk_agendamento_horario UNIQUE (horario),
    CONSTRAINT ck_agendamento_horario CHECK (horario BETWEEN 9 AND 19)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
